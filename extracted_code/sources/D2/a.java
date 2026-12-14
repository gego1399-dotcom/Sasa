package D2;

import A.B;
import C2.y;
import Rd.C0808j0;
import Rd.C0822q0;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import h2.v;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import o2.InterfaceC4482g;

/* loaded from: classes3.dex */
public class a implements com.google.gson.internal.n, gd.q, h2.o, InterfaceC4482g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3157a;

    /* renamed from: b, reason: collision with root package name */
    public String f3158b;

    public /* synthetic */ a(int i10) {
        this.f3157a = i10;
    }

    public static a q() {
        return new a(String.valueOf(','), 9);
    }

    public static a r(String str) {
        return new a(str, 9);
    }

    public static a s(y yVar) {
        String str;
        yVar.N(2);
        int z5 = yVar.z();
        int i10 = z5 >> 1;
        int z6 = ((yVar.z() >> 3) & 31) | ((z5 & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder m = j0.f.m(str);
        m.append(i10 < 10 ? ".0" : ".");
        m.append(i10);
        return new a(B.j(z6, z6 < 10 ? ".0" : ".", m), 0, false);
    }

    public static CharSequence v(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public static String x(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e10);
                str2 = B.n(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return j0.f.i(str, " : ", str2);
    }

    @Override // o2.InterfaceC4482g
    public boolean a() {
        return false;
    }

    @Override // gd.q
    public Iterator b(gd.r rVar, CharSequence charSequence) {
        return new gd.p(this, rVar, charSequence, 1);
    }

    @Override // o2.InterfaceC4482g
    public void c(Executor executor, Qf.g gVar) {
        throw new IllegalStateException("Calling addOnTerminatedCallback() when ".concat(this.f3158b));
    }

    @Override // o2.InterfaceC4482g
    public void close() {
    }

    @Override // o2.InterfaceC4482g
    public void d(Qf.g gVar) {
        throw new IllegalStateException("Calling removeOnTerminatedCallback() when ".concat(this.f3158b));
    }

    @Override // o2.InterfaceC4482g
    public void e() {
        throw new IllegalStateException("Calling clearConsoleCallback() when " + this.f3158b);
    }

    public void f(StringBuilder sb2, AbstractCollection abstractCollection) {
        l(sb2, abstractCollection.iterator());
    }

    @Override // h2.o
    public boolean g(CharSequence charSequence, int i10, int i11, v vVar) {
        if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f3158b)) {
            return true;
        }
        vVar.f46123c = (vVar.f46123c & 3) | 4;
        return false;
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        switch (this.f3157a) {
            case 7:
                throw new com.google.gson.m(this.f3158b);
            default:
                throw new com.google.gson.m(this.f3158b);
        }
    }

    @Override // h2.o
    public Object i() {
        return this;
    }

    @Override // o2.InterfaceC4482g
    public void j(Executor executor, Ch.d dVar) {
        throw new IllegalStateException("Calling setConsoleCallback() when " + this.f3158b);
    }

    public void l(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                sb2.append(v(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f3158b);
                    sb2.append(v(it.next()));
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public C0808j0 m() {
        String str = this.f3158b;
        if (str != null) {
            return new C0808j0(str);
        }
        throw new IllegalStateException("Missing required properties: content");
    }

    @Override // o2.InterfaceC4482g
    public ListenableFuture n(String str) {
        throw new IllegalStateException("Calling evaluateJavaScriptAsync() when " + this.f3158b);
    }

    public C0822q0 o() {
        String str = this.f3158b;
        if (str != null) {
            return new C0822q0(str);
        }
        throw new IllegalStateException("Missing required properties: identifier");
    }

    public String p(List list) {
        Iterator it = list.iterator();
        StringBuilder sb2 = new StringBuilder();
        l(sb2, it);
        return sb2.toString();
    }

    public void t(String str) {
        if (str == null) {
            throw new NullPointerException("Null content");
        }
        this.f3158b = str;
    }

    public String toString() {
        switch (this.f3157a) {
            case 1:
                return B.q(new StringBuilder("Phase('"), this.f3158b, "')");
            case 5:
                return this.f3158b;
            default:
                return super.toString();
        }
    }

    public void u(String str) {
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        this.f3158b = str;
    }

    public void w(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            x(this.f3158b, str, objArr);
        }
    }

    public /* synthetic */ a(String str, int i10, boolean z5) {
        this.f3157a = i10;
        this.f3158b = str;
    }

    public a(String str, int i10) {
        this.f3157a = i10;
        switch (i10) {
            case 9:
                str.getClass();
                this.f3158b = str;
                break;
            default:
                this.f3158b = j0.f.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
                break;
        }
    }
}
