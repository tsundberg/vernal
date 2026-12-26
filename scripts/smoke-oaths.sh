#!/usr/bin/env bash
# Smoke contract: prove that the test suite can fail.
# 1. The suite is green and at least one oath example ran.
# 2. An oath with a wrong expected value turns ./mvnw test red.
# 3. A plausible defect in production code turns ./mvnw test red.
# Runs against a temporary copy; the working tree is never touched.
set -euo pipefail

# Check 2: a bound value in an oath, and a wrong one to put in its place.
OATH_FILE="varar/vernal.md"
OATH_TRUE="has a 12–1 momentum of 35.00 %"
OATH_FALSE="has a 12–1 momentum of 36.00 %"

# Check 3: a line in production code, and a mistake a developer could make there.
DEFECT_FILE="src/main/java/com/vernal/EndValue.java"
DEFECT_CODE="amount.kronor().subtract(startKronor)"
DEFECT_MISTAKE="startKronor.subtract(amount.kronor())"

REPO_ROOT="$(git rev-parse --show-toplevel)"
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
tar --exclude='./.git' --exclude='./target' --exclude='./holdings.csv' --exclude='./innehav.csv' \
  -cf - -C "$REPO_ROOT" . | tar -xf - -C "$tmp"

fail=0

suite_is_green() {
  "$tmp/mvnw" -B -q -f "$tmp/pom.xml" test >"$tmp/output.txt" 2>&1
}

# Replaces text in a file, and fails if the text is not there.
replace() {
  FROM="$2" TO="$3" perl -0pi -e \
    '$n = s/\Q$ENV{FROM}\E/$ENV{TO}/; END { exit($n ? 0 : 1) }' "$1"
}

if ! suite_is_green; then
  echo "SMOKE FAIL: the suite is red before anything was broken"
  grep -m 5 '^\[ERROR\]' "$tmp/output.txt" || true
  exit 1
fi

report="$tmp/target/surefire-reports/TEST-varar.RunVararTest.xml"
examples=$(grep -c '<testcase' "$report" 2>/dev/null || true)
if [ "${examples:-0}" -eq 0 ]; then
  echo "SMOKE FAIL: no oath examples ran; check varar.config.json and the surefire version"
  exit 1
fi
echo "ok: $examples oath examples ran"

if ! replace "$tmp/$OATH_FILE" "$OATH_TRUE" "$OATH_FALSE"; then
  echo "SMOKE FAIL: '$OATH_TRUE' is not in $OATH_FILE; update this script"
  fail=1
elif suite_is_green; then
  echo "SMOKE FAIL: a false oath did not turn ./mvnw test red"
  fail=1
else
  echo "ok: a false oath turned ./mvnw test red"
fi
cp "$REPO_ROOT/$OATH_FILE" "$tmp/$OATH_FILE"

if [ -z "$DEFECT_FILE" ]; then
  echo "SMOKE FAIL: no production defect chosen; fill in DEFECT_FILE, DEFECT_CODE and DEFECT_MISTAKE in this script"
  fail=1
elif ! replace "$tmp/$DEFECT_FILE" "$DEFECT_CODE" "$DEFECT_MISTAKE"; then
  echo "SMOKE FAIL: '$DEFECT_CODE' is not in $DEFECT_FILE; update this script"
  fail=1
elif suite_is_green; then
  echo "SMOKE FAIL: a plausible defect in $DEFECT_FILE did not turn ./mvnw test red"
  fail=1
elif grep -q 'COMPILATION ERROR' "$tmp/output.txt"; then
  echo "SMOKE FAIL: the defect in $DEFECT_FILE does not compile, so no test caught it"
  fail=1
else
  echo "ok: a plausible defect in $DEFECT_FILE turned ./mvnw test red"
fi

exit "$fail"
