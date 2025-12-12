package transformasi;

/** MatrixFmt - format Matrix3 menjadi string (short helper). */
public final class MatrixFmt {
    private MatrixFmt() { }

    public static String format(Transform.Matrix3 m) {
        return String.format("[ %.3f   %.3f   %.3f ]%n[ %.3f   %.3f   %.3f ]%n[ 0.000   0.000   1.000 ]",
                m.a00, m.a01, m.a02, m.a10, m.a11, m.a12);
    }
}
