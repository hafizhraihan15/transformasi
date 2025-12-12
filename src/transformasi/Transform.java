package transformasi;

/**
 * Transform - utilitas matriks 3x3 (homogen) dan operasi compose/decompose.
 * Nama short sesuai permintaan.
 */
public final class Transform {

    private Transform() { }

    /** Immutable 3x3 (top-left 2x3 stored) */
    public static class Matrix3 {
        public final double a00, a01, a02;
        public final double a10, a11, a12;

        public Matrix3(double a00, double a01, double a02,
                       double a10, double a11, double a12) {
            this.a00 = a00; this.a01 = a01; this.a02 = a02;
            this.a10 = a10; this.a11 = a11; this.a12 = a12;
        }

        public static Matrix3 id() { return new Matrix3(1,0,0, 0,1,0); }

        /** multiply this * other (apply other after this) */
        public Matrix3 multiply(Matrix3 oth) {
            double b00 = oth.a00, b01 = oth.a01, b02 = oth.a02;
            double b10 = oth.a10, b11 = oth.a11, b12 = oth.a12;

            double r00 = a00 * b00 + a01 * b10;
            double r01 = a00 * b01 + a01 * b11;
            double r02 = a00 * b02 + a01 * b12 + a02;

            double r10 = a10 * b00 + a11 * b10;
            double r11 = a10 * b01 + a11 * b11;
            double r12 = a10 * b02 + a11 * b12 + a12;

            return new Matrix3(r00, r01, r02, r10, r11, r12);
        }

        public String pretty() {
            return String.format("[ %.3f   %.3f   %.3f ]%n[ %.3f   %.3f   %.3f ]%n[ 0.000   0.000   1.000 ]",
                    a00, a01, a02, a10, a11, a12);
        }
    }

    // factory
    public static Matrix3 translation(double tx, double ty) {
        return new Matrix3(1,0,tx, 0,1,ty);
    }

    public static Matrix3 rotation(double deg) {
        double r = Math.toRadians(deg);
        double c = Math.cos(r), s = Math.sin(r);
        return new Matrix3(c, -s, 0, s, c, 0);
    }

    public static Matrix3 scale(double sx, double sy) {
        return new Matrix3(sx, 0, 0, 0, sy, 0);
    }

    /** compose properties (Scale -> Rotate -> Translate), JavaFX-like: M = T * R * S */
    public static Matrix3 compose(double scaleX, double scaleY, double rotateDeg, double tx, double ty) {
        Matrix3 S = scale(scaleX, scaleY);
        Matrix3 R = rotation(rotateDeg);
        Matrix3 T = translation(tx, ty);
        return T.multiply(R.multiply(S));
    }

    /** decompose M (assumed T * R * S) into tx,ty,rotationDeg,scaleX,scaleY */
    public static Decomposed decompose(Matrix3 M) {
        double a00 = M.a00, a01 = M.a01, a02 = M.a02;
        double a10 = M.a10, a11 = M.a11, a12 = M.a12;

        double tx = a02;
        double ty = a12;

        double scaleX = Math.hypot(a00, a10);
        double scaleY = Math.hypot(a01, a11);

        double rotRad = Math.atan2(a10, a00);
        double rotDeg = Math.toDegrees(rotRad);

        return new Decomposed(tx, ty, rotDeg, scaleX, scaleY);
    }

    public static class Decomposed {
        public final double tx, ty;
        public final double rotationDeg;
        public final double scaleX, scaleY;

        public Decomposed(double tx, double ty, double rotationDeg, double scaleX, double scaleY) {
            this.tx = tx; this.ty = ty;
            this.rotationDeg = rotationDeg;
            this.scaleX = scaleX; this.scaleY = scaleY;
        }
    }
}
