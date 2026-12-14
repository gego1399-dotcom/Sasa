package androidx.fragment.app;

import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;
import m2.AbstractC4195c;
import m2.C4193a;
import m2.C4194b;

/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1292a extends u0 implements InterfaceC1307h0 {

    /* renamed from: t, reason: collision with root package name */
    public final k0 f21475t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f21476v;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1292a(androidx.fragment.app.k0 r3) {
        /*
            r2 = this;
            androidx.fragment.app.b0 r0 = r3.J()
            androidx.fragment.app.T r1 = r3.f21552x
            if (r1 == 0) goto Lf
            androidx.fragment.app.N r1 = r1.f21463b
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L10
        Lf:
            r1 = 0
        L10:
            r2.<init>(r0, r1)
            r0 = -1
            r2.f21476v = r0
            r2.f21475t = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C1292a.<init>(androidx.fragment.app.k0):void");
    }

    @Override // androidx.fragment.app.InterfaceC1307h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (k0.L(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f21626i) {
            return true;
        }
        this.f21475t.f21535d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.u0
    public final void e(int i10, I i11, String str, int i12) {
        String str2 = i11.mPreviousWho;
        if (str2 != null) {
            C4194b c4194b = AbstractC4195c.f51596a;
            AbstractC4195c.b(new C4193a(i11, str2));
            AbstractC4195c.a(i11).getClass();
        }
        Class<?> cls = i11.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = i11.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(i11);
                sb2.append(": was ");
                throw new IllegalStateException(Rh.C.u(sb2, i11.mTag, " now ", str));
            }
            i11.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + i11 + " with tag " + str + " to container view with no id");
            }
            int i13 = i11.mFragmentId;
            if (i13 != 0 && i13 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + i11 + ": was " + i11.mFragmentId + " now " + i10);
            }
            i11.mFragmentId = i10;
            i11.mContainerId = i10;
        }
        b(new t0(i11, i12));
        i11.mFragmentManager = this.f21475t;
    }

    public final void f(int i10) {
        if (this.f21626i) {
            if (k0.L(2)) {
                toString();
            }
            ArrayList arrayList = this.f21620c;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                t0 t0Var = (t0) arrayList.get(i11);
                I i12 = t0Var.f21608b;
                if (i12 != null) {
                    i12.mBackStackNesting += i10;
                    if (k0.L(2)) {
                        Objects.toString(t0Var.f21608b);
                        int i13 = t0Var.f21608b.mBackStackNesting;
                    }
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f21620c;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            t0 t0Var = (t0) arrayList.get(size);
            if (t0Var.f21609c) {
                if (t0Var.f21607a == 8) {
                    t0Var.f21609c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i10 = t0Var.f21608b.mContainerId;
                    t0Var.f21607a = 2;
                    t0Var.f21609c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        t0 t0Var2 = (t0) arrayList.get(i11);
                        if (t0Var2.f21609c && t0Var2.f21608b.mContainerId == i10) {
                            arrayList.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int h() {
        return i(false, true);
    }

    public final int i(boolean z5, boolean z6) {
        if (this.u) {
            throw new IllegalStateException("commit already called");
        }
        if (k0.L(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new E0());
            j("  ", printWriter, true);
            printWriter.close();
        }
        this.u = true;
        boolean z10 = this.f21626i;
        k0 k0Var = this.f21475t;
        if (z10) {
            this.f21476v = k0Var.f21542k.getAndIncrement();
        } else {
            this.f21476v = -1;
        }
        if (z6) {
            k0Var.x(this, z5);
        }
        return this.f21476v;
    }

    public final void j(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f21628k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f21476v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.u);
            if (this.f21625h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f21625h));
            }
            if (this.f21621d != 0 || this.f21622e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f21621d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f21622e));
            }
            if (this.f21623f != 0 || this.f21624g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f21623f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f21624g));
            }
            if (this.f21629l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f21629l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.m);
            }
            if (this.n != 0 || this.f21630o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f21630o);
            }
        }
        ArrayList arrayList = this.f21620c;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = (t0) arrayList.get(i10);
            switch (t0Var.f21607a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + t0Var.f21607a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(t0Var.f21608b);
            if (z5) {
                if (t0Var.f21610d != 0 || t0Var.f21611e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(t0Var.f21610d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(t0Var.f21611e));
                }
                if (t0Var.f21612f != 0 || t0Var.f21613g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(t0Var.f21612f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(t0Var.f21613g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f21476v >= 0) {
            sb2.append(" #");
            sb2.append(this.f21476v);
        }
        if (this.f21628k != null) {
            sb2.append(" ");
            sb2.append(this.f21628k);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
