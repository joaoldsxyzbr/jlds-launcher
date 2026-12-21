#!/usr/bin/env bash
set -u

log_file="gradle-instrumented.log"

gradle connectedDebugAndroidTest --stacktrace --console=plain > "$log_file" 2>&1
status=$?

grep -E '(^e: |^error:|failure:|FAILURE:|what went wrong|What went wrong|execution failed|Execution failed|unresolved reference|could not|Could not|exception|Exception|assertion|Assertion| FAILED$|[1-9][0-9]* failed)' "$log_file" | head -n 30 | sed 's/^/::error::/' || true
tail -n 60 "$log_file"

exit "$status"
