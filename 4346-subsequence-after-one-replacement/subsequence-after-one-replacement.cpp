
class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int n = s.size();
        int m = t.size();

        if (n > m) return false;

        int dp0 = 0; // Matched without replacement
        int dp1 = 0; // Matched with at most one replacement

        for (char c : t) {
            int next1 = dp1;

            // Option 1: Match normally
            if (dp1 < n && s[dp1] == c) {
                next1 = max(next1, dp1 + 1);
            }

            // Option 2: Use one replacement
            if (dp0 < n) {
                next1 = max(next1, dp0 + 1);
            }

            // Update without replacement
            if (dp0 < n && s[dp0] == c) {
                dp0++;
            }

            dp1 = next1;

            if (dp1 == n) return true;
        }

        return false;
    }
};
