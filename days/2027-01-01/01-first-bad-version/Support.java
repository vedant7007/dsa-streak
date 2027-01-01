// Local stand-in for LeetCode's VersionControl parent class.
class VersionControl {
    static int bad;
    static int calls;

    boolean isBadVersion(int version) {
        calls++;
        return version >= bad;
    }
}
