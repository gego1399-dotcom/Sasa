package h2;

import Em.X;
import i2.C3654a;
import i2.C3655b;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f46120d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f46121a;

    /* renamed from: b, reason: collision with root package name */
    public final X f46122b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f46123c = 0;

    public v(X x10, int i10) {
        this.f46122b = x10;
        this.f46121a = i10;
    }

    public final int a(int i10) {
        C3654a b7 = b();
        int a2 = b7.a(16);
        if (a2 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b7.f46662d;
        int i11 = a2 + b7.f46659a;
        return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
    }

    public final C3654a b() {
        ThreadLocal threadLocal = f46120d;
        C3654a c3654a = (C3654a) threadLocal.get();
        if (c3654a == null) {
            c3654a = new C3654a();
            threadLocal.set(c3654a);
        }
        C3655b c3655b = (C3655b) this.f46122b.f4418b;
        int a2 = c3655b.a(6);
        if (a2 != 0) {
            int i10 = a2 + c3655b.f46659a;
            int i11 = (this.f46121a * 4) + ((ByteBuffer) c3655b.f46662d).getInt(i10) + i10 + 4;
            int i12 = ((ByteBuffer) c3655b.f46662d).getInt(i11) + i11;
            ByteBuffer byteBuffer = (ByteBuffer) c3655b.f46662d;
            c3654a.f46662d = byteBuffer;
            if (byteBuffer != null) {
                c3654a.f46659a = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                c3654a.f46660b = i13;
                c3654a.f46661c = ((ByteBuffer) c3654a.f46662d).getShort(i13);
                return c3654a;
            }
            c3654a.f46659a = 0;
            c3654a.f46660b = 0;
            c3654a.f46661c = 0;
        }
        return c3654a;
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        C3654a b7 = b();
        int a2 = b7.a(4);
        sb2.append(Integer.toHexString(a2 != 0 ? ((ByteBuffer) b7.f46662d).getInt(a2 + b7.f46659a) : 0));
        sb2.append(", codepoints:");
        C3654a b8 = b();
        int a10 = b8.a(16);
        if (a10 != 0) {
            int i11 = a10 + b8.f46659a;
            i10 = ((ByteBuffer) b8.f46662d).getInt(((ByteBuffer) b8.f46662d).getInt(i11) + i11);
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(Integer.toHexString(a(i12)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
