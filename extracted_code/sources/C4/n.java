package C4;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final o[] f2557a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2558b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f2559c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2560d;

    public n(String str, o[] oVarArr) {
        this.f2558b = str;
        this.f2559c = null;
        this.f2557a = oVarArr;
        this.f2560d = 0;
    }

    public final void a(int i10) {
        int i11 = this.f2560d;
        if (i10 == i11) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
        sb2.append(i11 != 0 ? i11 != 1 ? "Unknown" : "ArrayBuffer" : "String");
        sb2.append(" expected, but got ");
        sb2.append(i10 != 0 ? i10 != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb2.toString());
    }

    public n(byte[] bArr, o[] oVarArr) {
        Objects.requireNonNull(bArr);
        this.f2559c = bArr;
        this.f2558b = null;
        this.f2557a = oVarArr;
        this.f2560d = 1;
    }
}
