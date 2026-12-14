package Ig;

import java.io.Closeable;
import java.io.Flushable;
import java.util.Arrays;

/* loaded from: classes4.dex */
public abstract class E implements Closeable, Flushable {

    /* renamed from: e, reason: collision with root package name */
    public String f7955e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7956f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7957g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7958h;

    /* renamed from: a, reason: collision with root package name */
    public int f7951a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int[] f7952b = new int[32];

    /* renamed from: c, reason: collision with root package name */
    public String[] f7953c = new String[32];

    /* renamed from: d, reason: collision with root package name */
    public int[] f7954d = new int[32];

    /* renamed from: i, reason: collision with root package name */
    public int f7959i = -1;

    public abstract E a();

    public abstract E b();

    public final void c() {
        int i10 = this.f7951a;
        int[] iArr = this.f7952b;
        if (i10 != iArr.length) {
            return;
        }
        if (i10 == 256) {
            throw new C0533t("Nesting too deep at " + f() + ": circular reference?");
        }
        this.f7952b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.f7953c;
        this.f7953c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.f7954d;
        this.f7954d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (this instanceof D) {
            D d7 = (D) this;
            Object[] objArr = d7.f7949j;
            d7.f7949j = Arrays.copyOf(objArr, objArr.length * 2);
        }
    }

    public abstract E d();

    public abstract E e();

    public final String f() {
        return S.c(this.f7951a, this.f7952b, this.f7953c, this.f7954d);
    }

    public abstract E g(String str);

    public abstract E h();

    public final int i() {
        int i10 = this.f7951a;
        if (i10 != 0) {
            return this.f7952b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void j(int i10) {
        int[] iArr = this.f7952b;
        int i11 = this.f7951a;
        this.f7951a = i11 + 1;
        iArr[i11] = i10;
    }

    public void k(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.f7955e = str;
    }

    public abstract E l(double d7);

    public abstract E m(long j10);

    public abstract E o(Float f6);

    public abstract E p(String str);

    public abstract E q(boolean z5);
}
