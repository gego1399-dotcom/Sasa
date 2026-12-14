package ql;

import j0.f;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ql.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4673a implements Comparable {

    /* renamed from: c, reason: collision with root package name */
    public static final C4673a f54412c = new C4673a(new byte[0]);

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f54413d;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f54414a;

    /* renamed from: b, reason: collision with root package name */
    public int f54415b;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.c(charArray, "toCharArray(...)");
        f54413d = charArray;
    }

    public C4673a(byte[] bArr) {
        this.f54414a = bArr;
    }

    public final byte a(int i10) {
        byte[] bArr = this.f54414a;
        if (i10 < 0 || i10 >= bArr.length) {
            throw new IndexOutOfBoundsException(f.j(f.l(i10, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        }
        return bArr[i10];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4673a other = (C4673a) obj;
        Intrinsics.d(other, "other");
        byte[] bArr = other.f54414a;
        if (other == this) {
            return 0;
        }
        byte[] bArr2 = this.f54414a;
        int min = Math.min(bArr2.length, bArr.length);
        for (int i10 = 0; i10 < min; i10++) {
            int e10 = Intrinsics.e(UByte.m77constructorimpl(bArr2[i10]) & 255, UByte.m77constructorimpl(bArr[i10]) & 255);
            if (e10 != 0) {
                return e10;
            }
        }
        return Intrinsics.e(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || C4673a.class != obj.getClass()) {
            return false;
        }
        C4673a c4673a = (C4673a) obj;
        byte[] bArr = c4673a.f54414a;
        int length = bArr.length;
        byte[] bArr2 = this.f54414a;
        if (length != bArr2.length) {
            return false;
        }
        int i11 = c4673a.f54415b;
        if (i11 == 0 || (i10 = this.f54415b) == 0 || i11 == i10) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f54415b;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = Arrays.hashCode(this.f54414a);
        this.f54415b = hashCode;
        return hashCode;
    }

    public final String toString() {
        byte[] bArr = this.f54414a;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String valueOf = String.valueOf(bArr.length);
        StringBuilder sb2 = new StringBuilder((bArr.length * 2) + valueOf.length() + 22);
        sb2.append("ByteString(size=");
        sb2.append(valueOf);
        sb2.append(" hex=");
        for (byte b7 : bArr) {
            char[] cArr = f54413d;
            sb2.append(cArr[(b7 >>> 4) & 15]);
            sb2.append(cArr[b7 & 15]);
        }
        sb2.append(')');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public /* synthetic */ C4673a(int i10, byte[] bArr) {
        this(0, bArr.length, bArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4673a(int i10, int i11, byte[] data) {
        this(ArraysKt.copyOfRange(data, i10, i11));
        Intrinsics.d(data, "data");
    }
}
