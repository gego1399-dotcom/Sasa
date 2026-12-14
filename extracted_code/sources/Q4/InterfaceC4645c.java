package q4;

/* renamed from: q4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC4645c extends AutoCloseable {
    void H();

    String M1(int i10);

    void Z(int i10, String str);

    byte[] getBlob(int i10);

    int getColumnCount();

    String getColumnName(int i10);

    long getLong(int i10);

    boolean isNull(int i10);

    boolean l2();

    void r(int i10, long j10);

    void reset();

    void s(int i10, byte[] bArr);

    void t(int i10);

    default boolean v1() {
        return getLong(0) != 0;
    }
}
