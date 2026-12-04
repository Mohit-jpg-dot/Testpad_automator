class Result {
  static long maxPieces(long k) {
    long h = k / 2;
    long v = k - h;
    return h * v;
  }
}