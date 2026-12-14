package Ig;

/* loaded from: classes4.dex */
public final class O extends r {
    public final /* synthetic */ int n;

    public /* synthetic */ O(int i10) {
        this.n = i10;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        switch (this.n) {
            case 0:
                return yVar.W0();
            case 1:
                return Boolean.valueOf(yVar.b());
            case 2:
                return Byte.valueOf((byte) S.g(yVar, "a byte", -128, 255));
            case 3:
                String W02 = yVar.W0();
                if (W02.length() <= 1) {
                    return Character.valueOf(W02.charAt(0));
                }
                throw new C0533t(A.B.B("Expected a char but was ", Rh.C.i('\"', "\"", W02), " at path ", yVar.a()));
            case 4:
                return Double.valueOf(yVar.nextDouble());
            case 5:
                float nextDouble = (float) yVar.nextDouble();
                if (yVar.f8074e || !Float.isInfinite(nextDouble)) {
                    return Float.valueOf(nextDouble);
                }
                throw new C0533t("JSON forbids NaN and infinities: " + nextDouble + " at path " + yVar.a());
            case 6:
                return Integer.valueOf(yVar.nextInt());
            case 7:
                return Long.valueOf(yVar.nextLong());
            default:
                return Short.valueOf((short) S.g(yVar, "a short", -32768, 32767));
        }
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        switch (this.n) {
            case 0:
                e10.p((String) obj);
                break;
            case 1:
                e10.q(((Boolean) obj).booleanValue());
                break;
            case 2:
                e10.m(((Byte) obj).intValue() & 255);
                break;
            case 3:
                e10.p(((Character) obj).toString());
                break;
            case 4:
                e10.l(((Double) obj).doubleValue());
                break;
            case 5:
                Float f6 = (Float) obj;
                f6.getClass();
                e10.o(f6);
                break;
            case 6:
                e10.m(((Integer) obj).intValue());
                break;
            case 7:
                e10.m(((Long) obj).longValue());
                break;
            default:
                e10.m(((Short) obj).intValue());
                break;
        }
    }

    public final String toString() {
        switch (this.n) {
            case 0:
                return "JsonAdapter(String)";
            case 1:
                return "JsonAdapter(Boolean)";
            case 2:
                return "JsonAdapter(Byte)";
            case 3:
                return "JsonAdapter(Character)";
            case 4:
                return "JsonAdapter(Double)";
            case 5:
                return "JsonAdapter(Float)";
            case 6:
                return "JsonAdapter(Integer)";
            case 7:
                return "JsonAdapter(Long)";
            default:
                return "JsonAdapter(Short)";
        }
    }
}
