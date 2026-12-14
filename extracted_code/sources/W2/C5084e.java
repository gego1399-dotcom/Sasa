package w2;

import A2.k;
import Em.X;
import Rj.InterfaceC0848d;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.m0;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;
import t2.C4843a;
import y.V;

/* renamed from: w2.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5084e extends AbstractC5080a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f56926a;

    /* renamed from: b, reason: collision with root package name */
    public final C5083d f56927b;

    public C5084e(InterfaceC1349x interfaceC1349x, m0 store) {
        this.f56926a = interfaceC1349x;
        Intrinsics.d(store, "store");
        C4843a defaultCreationExtras = C4843a.f55088b;
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        X x10 = new X(store, C5083d.f56923A, defaultCreationExtras);
        InterfaceC0848d D10 = k.D(C5083d.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f56927b = (C5083d) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
    }

    public final void b(String str, PrintWriter printWriter) {
        C5083d c5083d = this.f56927b;
        if (c5083d.f56924y.f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i10 = 0; i10 < c5083d.f56924y.f(); i10++) {
                C5081b c5081b = (C5081b) c5083d.f56924y.g(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(c5083d.f56924y.d(i10));
                printWriter.print(": ");
                printWriter.println(c5081b.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println(c5081b.f56918c);
                com.google.android.gms.auth.api.signin.internal.b bVar = c5081b.f56918c;
                String str3 = str2 + "  ";
                bVar.getClass();
                printWriter.print(str3);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(bVar.f28658a);
                if (bVar.f28659b || bVar.f28662e) {
                    printWriter.print(str3);
                    printWriter.print("mStarted=");
                    printWriter.print(bVar.f28659b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(bVar.f28662e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (bVar.f28660c || bVar.f28661d) {
                    printWriter.print(str3);
                    printWriter.print("mAbandoned=");
                    printWriter.print(bVar.f28660c);
                    printWriter.print(" mReset=");
                    printWriter.println(bVar.f28661d);
                }
                if (bVar.f28664g != null) {
                    printWriter.print(str3);
                    printWriter.print("mTask=");
                    printWriter.print(bVar.f28664g);
                    printWriter.print(" waiting=");
                    bVar.f28664g.getClass();
                    printWriter.println(false);
                }
                if (bVar.f28665h != null) {
                    printWriter.print(str3);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(bVar.f28665h);
                    printWriter.print(" waiting=");
                    bVar.f28665h.getClass();
                    printWriter.println(false);
                }
                if (c5081b.f56920e != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(c5081b.f56920e);
                    C5082c c5082c = c5081b.f56920e;
                    c5082c.getClass();
                    printWriter.print(str2 + "  ");
                    printWriter.print("mDeliveredData=");
                    printWriter.println(c5082c.f56922b);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                com.google.android.gms.auth.api.signin.internal.b bVar2 = c5081b.f56918c;
                Object value = c5081b.getValue();
                bVar2.getClass();
                StringBuilder sb2 = new StringBuilder(64);
                if (value == null) {
                    sb2.append("null");
                } else {
                    Class<?> cls = value.getClass();
                    sb2.append(cls.getSimpleName());
                    sb2.append("{");
                    sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb2.append("}");
                }
                printWriter.println(sb2.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(c5081b.hasActiveObservers());
            }
        }
    }

    public final void c() {
        V v10 = this.f56927b.f56924y;
        int f6 = v10.f();
        for (int i10 = 0; i10 < f6; i10++) {
            ((C5081b) v10.g(i10)).b();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f56926a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
