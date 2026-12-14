package Vl;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1022m implements Serializable, Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final C1022m f17163d = new C1022m(new byte[0]);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17164a;

    /* renamed from: b, reason: collision with root package name */
    public transient int f17165b;

    /* renamed from: c, reason: collision with root package name */
    public transient String f17166c;

    public C1022m(byte[] data) {
        Intrinsics.d(data, "data");
        this.f17164a = data;
    }

    public static int f(C1022m c1022m, C1022m other) {
        c1022m.getClass();
        Intrinsics.d(other, "other");
        return c1022m.e(0, other.g());
    }

    public static int j(C1022m c1022m, C1022m other) {
        c1022m.getClass();
        Intrinsics.d(other, "other");
        return c1022m.i(other.g());
    }

    public static /* synthetic */ C1022m n(C1022m c1022m, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = -1234567890;
        }
        return c1022m.m(i10, i11);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IOException {
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new IllegalArgumentException(j0.f.f(readInt, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[readInt];
        int i10 = 0;
        while (i10 < readInt) {
            int read = objectInputStream.read(bArr, i10, readInt - i10);
            if (read == -1) {
                throw new EOFException();
            }
            i10 += read;
        }
        C1022m c1022m = new C1022m(bArr);
        Field declaredField = C1022m.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, c1022m.f17164a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f17164a.length);
        objectOutputStream.write(this.f17164a);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1022m other) {
        Intrinsics.d(other, "other");
        int c2 = c();
        int c4 = other.c();
        int min = Math.min(c2, c4);
        for (int i10 = 0; i10 < min; i10++) {
            int h6 = h(i10) & 255;
            int h10 = other.h(i10) & 255;
            if (h6 != h10) {
                return h6 < h10 ? -1 : 1;
            }
        }
        if (c2 == c4) {
            return 0;
        }
        return c2 < c4 ? -1 : 1;
    }

    public C1022m b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f17164a, 0, c());
        byte[] digest = messageDigest.digest();
        Intrinsics.checkNotNull(digest);
        return new C1022m(digest);
    }

    public int c() {
        return this.f17164a.length;
    }

    public String d() {
        byte[] bArr = this.f17164a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b7 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = Wl.b.f18100a;
            cArr[i10] = cArr2[(b7 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    public int e(int i10, byte[] other) {
        Intrinsics.d(other, "other");
        int length = this.f17164a.length - other.length;
        int max = Math.max(i10, 0);
        if (max > length) {
            return -1;
        }
        while (!AbstractC1011b.a(max, 0, other.length, this.f17164a, other)) {
            if (max == length) {
                return -1;
            }
            max++;
        }
        return max;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1022m) {
            C1022m c1022m = (C1022m) obj;
            int c2 = c1022m.c();
            byte[] bArr = this.f17164a;
            if (c2 == bArr.length && c1022m.l(bArr, 0, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte[] g() {
        return this.f17164a;
    }

    public byte h(int i10) {
        return this.f17164a[i10];
    }

    public int hashCode() {
        int i10 = this.f17165b;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = Arrays.hashCode(this.f17164a);
        this.f17165b = hashCode;
        return hashCode;
    }

    public int i(byte[] other) {
        Intrinsics.d(other, "other");
        for (int min = Math.min(c(), this.f17164a.length - other.length); -1 < min; min--) {
            if (AbstractC1011b.a(min, 0, other.length, this.f17164a, other)) {
                return min;
            }
        }
        return -1;
    }

    public boolean k(int i10, C1022m other, int i11) {
        Intrinsics.d(other, "other");
        return other.l(this.f17164a, 0, i10, i11);
    }

    public boolean l(byte[] other, int i10, int i11, int i12) {
        Intrinsics.d(other, "other");
        if (i10 < 0) {
            return false;
        }
        byte[] bArr = this.f17164a;
        return i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && AbstractC1011b.a(i10, i11, i12, bArr, other);
    }

    public C1022m m(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = c();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f17164a;
        if (i11 > bArr.length) {
            throw new IllegalArgumentException(j0.f.j(new StringBuilder("endIndex > length("), this.f17164a.length, ')').toString());
        }
        if (i11 - i10 >= 0) {
            return (i10 == 0 && i11 == bArr.length) ? this : new C1022m(ArraysKt.copyOfRange(bArr, i10, i11));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public C1022m p() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f17164a;
            if (i10 >= bArr.length) {
                return this;
            }
            byte b7 = bArr[i10];
            if (b7 >= 65 && b7 <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.c(copyOf, "copyOf(...)");
                copyOf[i10] = (byte) (b7 + 32);
                for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                    byte b8 = copyOf[i11];
                    if (b8 >= 65 && b8 <= 90) {
                        copyOf[i11] = (byte) (b8 + 32);
                    }
                }
                return new C1022m(copyOf);
            }
            i10++;
        }
    }

    public byte[] r() {
        byte[] bArr = this.f17164a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    public final String s() {
        String str = this.f17166c;
        if (str != null) {
            return str;
        }
        byte[] g8 = g();
        Intrinsics.d(g8, "<this>");
        String str2 = new String(g8, kotlin.text.a.f50919a);
        this.f17166c = str2;
        return str2;
    }

    public void t(C1019j c1019j, int i10) {
        c1019j.write(this.f17164a, 0, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x00fb, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0137, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x013b, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00db, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017a, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0181, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0173, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01b3, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01b6, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01b9, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0147, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01bc, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x007a, code lost:
    
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0099, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c9, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0088, code lost:
    
        if (r6 == 64) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0103, code lost:
    
        if (r6 == 64) goto L181;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.C1022m.toString():java.lang.String");
    }
}
