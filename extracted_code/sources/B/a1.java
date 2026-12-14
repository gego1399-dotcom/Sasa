package B;

import R1.InterfaceC0779x;
import android.graphics.Bitmap;
import android.view.View;
import h0.AbstractC3508t;
import h0.InterfaceC3476c;
import java.lang.reflect.Array;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a1 implements T0, i1.q, InterfaceC0779x, InterfaceC3476c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1117a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1118b;

    /* renamed from: c, reason: collision with root package name */
    public int f1119c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1120d;

    public /* synthetic */ a1(Object obj, int i10, int i11, int i12) {
        this.f1117a = i12;
        this.f1118b = i10;
        this.f1119c = i11;
        this.f1120d = obj;
    }

    @Override // R1.InterfaceC0779x
    public R1.H0 C(R1.H0 h02, View view) {
        View view2 = (View) this.f1120d;
        int i10 = h02.f13098a.i(519).f6918b;
        int i11 = this.f1118b;
        if (i11 >= 0) {
            view2.getLayoutParams().height = i11 + i10;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f1119c + i10, view2.getPaddingRight(), view2.getPaddingBottom());
        return h02;
    }

    @Override // h0.InterfaceC3476c
    public void c(int i10, int i11, int i12) {
        int i13 = this.f1119c == 0 ? this.f1118b : 0;
        ((InterfaceC3476c) this.f1120d).c(i10 + i13, i11 + i13, i12);
    }

    @Override // h0.InterfaceC3476c
    public void d(int i10, int i11) {
        ((InterfaceC3476c) this.f1120d).d(i10 + (this.f1119c == 0 ? this.f1118b : 0), i11);
    }

    @Override // h0.InterfaceC3476c
    public void e(Object obj, Function2 function2) {
        ((InterfaceC3476c) this.f1120d).e(obj, function2);
    }

    @Override // h0.InterfaceC3476c
    public void f(int i10, Object obj) {
        ((InterfaceC3476c) this.f1120d).f(i10 + (this.f1119c == 0 ? this.f1118b : 0), obj);
    }

    @Override // B.T0
    public int g() {
        return this.f1119c;
    }

    @Override // h0.InterfaceC3476c
    public Object i() {
        return ((InterfaceC3476c) this.f1120d).i();
    }

    @Override // h0.InterfaceC3476c
    public void k(int i10, Object obj) {
        ((InterfaceC3476c) this.f1120d).k(i10 + (this.f1119c == 0 ? this.f1118b : 0), obj);
    }

    @Override // B.T0
    public int l() {
        return this.f1118b;
    }

    @Override // h0.InterfaceC3476c
    public void m(Object obj) {
        this.f1119c++;
        ((InterfaceC3476c) this.f1120d).m(obj);
    }

    @Override // h0.InterfaceC3476c
    public void n() {
        ((InterfaceC3476c) this.f1120d).n();
    }

    @Override // i1.q
    public int o(int i10) {
        int o3 = ((i1.q) this.f1120d).o(i10);
        if (i10 >= 0 && i10 <= this.f1119c) {
            P.E0.c(o3, this.f1118b, i10);
        }
        return o3;
    }

    @Override // B.R0
    public AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f1120d).p(j10, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // h0.InterfaceC3476c
    public void q() {
        if (!(this.f1119c > 0)) {
            AbstractC3508t.c("OffsetApplier up called with no corresponding down");
        }
        this.f1119c--;
        ((InterfaceC3476c) this.f1120d).q();
    }

    @Override // i1.q
    public int r(int i10) {
        int r5 = ((i1.q) this.f1120d).r(i10);
        if (i10 >= 0 && i10 <= this.f1118b) {
            P.E0.b(r5, this.f1119c, i10);
        }
        return r5;
    }

    @Override // B.R0
    public AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f1120d).s(j10, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    public byte t(int i10, int i11) {
        return ((byte[][]) this.f1120d)[i11][i10];
    }

    public String toString() {
        switch (this.f1117a) {
            case 8:
                int i10 = this.f1118b;
                int i11 = this.f1119c;
                StringBuilder sb2 = new StringBuilder((i10 * 2 * i11) + 2);
                for (int i12 = 0; i12 < i11; i12++) {
                    byte[] bArr = ((byte[][]) this.f1120d)[i12];
                    for (int i13 = 0; i13 < i10; i13++) {
                        byte b7 = bArr[i13];
                        if (b7 == 0) {
                            sb2.append(" 0");
                        } else if (b7 != 1) {
                            sb2.append("  ");
                        } else {
                            sb2.append(" 1");
                        }
                    }
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i10, int i11, int i12) {
        ((byte[][]) this.f1120d)[i11][i10] = (byte) i12;
    }

    public void v(int i10, int i11, boolean z5) {
        ((byte[][]) this.f1120d)[i11][i10] = z5 ? (byte) 1 : (byte) 0;
    }

    public a1(int i10, int i11) {
        this.f1117a = 8;
        this.f1120d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f1118b = i10;
        this.f1119c = i11;
    }

    public a1(String str, int i10, int i11, int i12, long j10) {
        this.f1117a = 7;
        this.f1120d = str;
        this.f1119c = i10;
        this.f1118b = i11;
    }

    public a1(Bitmap bitmap, int i10, int i11) {
        this.f1117a = 6;
        Intrinsics.d(bitmap, "bitmap");
        this.f1120d = bitmap;
        this.f1118b = i10;
        this.f1119c = i11;
    }

    public a1(i1.q qVar, int i10, int i11) {
        this.f1117a = 3;
        this.f1120d = qVar;
        this.f1118b = i10;
        this.f1119c = i11;
    }

    public a1(InterfaceC3476c interfaceC3476c, int i10) {
        this.f1117a = 5;
        this.f1120d = interfaceC3476c;
        this.f1118b = i10;
    }

    public a1(View view, int i10, int i11) {
        this.f1117a = 4;
        this.f1118b = i10;
        this.f1120d = view;
        this.f1119c = i11;
    }

    public a1(int i10, int i11, InterfaceC0171y interfaceC0171y) {
        this.f1117a = 0;
        this.f1118b = i10;
        this.f1119c = i11;
        this.f1120d = new V0(new D(i10, i11, interfaceC0171y));
    }
}
