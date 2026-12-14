package E6;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class z extends Exception {

    /* renamed from: f, reason: collision with root package name */
    public static final StackTraceElement[] f4129f = new StackTraceElement[0];

    /* renamed from: a, reason: collision with root package name */
    public final List f4130a;

    /* renamed from: b, reason: collision with root package name */
    public C6.f f4131b;

    /* renamed from: c, reason: collision with root package name */
    public int f4132c;

    /* renamed from: d, reason: collision with root package name */
    public Class f4133d;

    /* renamed from: e, reason: collision with root package name */
    public final String f4134e;

    public z(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    public static void a(Throwable th2, ArrayList arrayList) {
        if (!(th2 instanceof z)) {
            arrayList.add(th2);
            return;
        }
        Iterator it = ((z) th2).f4130a.iterator();
        while (it.hasNext()) {
            a((Throwable) it.next(), arrayList);
        }
    }

    public static void b(List list, y yVar) {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            yVar.append("Cause (");
            int i11 = i10 + 1;
            yVar.append(String.valueOf(i11));
            yVar.append(" of ");
            yVar.append(String.valueOf(size));
            yVar.append("): ");
            Throwable th2 = (Throwable) list.get(i10);
            if (th2 instanceof z) {
                ((z) th2).d(yVar);
            } else {
                c(th2, yVar);
            }
            i10 = i11;
        }
    }

    public static void c(Throwable th2, Appendable appendable) {
        try {
            appendable.append(th2.getClass().toString()).append(": ").append(th2.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th2);
        }
    }

    public final void d(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f4130a, new y(appendable));
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f4134e);
        String str3 = "";
        if (this.f4133d != null) {
            str = ", " + this.f4133d;
        } else {
            str = "";
        }
        sb2.append(str);
        int i10 = this.f4132c;
        if (i10 != 0) {
            str2 = ", ".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "MEMORY_CACHE" : "RESOURCE_DISK_CACHE" : "DATA_DISK_CACHE" : "REMOTE" : "LOCAL");
        } else {
            str2 = "";
        }
        sb2.append(str2);
        if (this.f4131b != null) {
            str3 = ", " + this.f4131b;
        }
        sb2.append(str3);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb2.toString();
        }
        if (arrayList.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(arrayList.size());
            sb2.append(" root causes:");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            sb2.append('\n');
            sb2.append(th2.getClass().getName());
            sb2.append('(');
            sb2.append(th2.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        d(System.err);
    }

    public z(String str, List list) {
        this.f4134e = str;
        setStackTrace(f4129f);
        this.f4130a = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        d(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        d(printWriter);
    }
}
