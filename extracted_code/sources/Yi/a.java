package Yi;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes4.dex */
public final class a extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final List f18940a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18941b;

    /* renamed from: c, reason: collision with root package name */
    public Throwable f18942c;

    /* renamed from: Yi.a$a, reason: collision with other inner class name */
    public static final class C0000a extends RuntimeException {
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public a(Throwable... thArr) {
        this(Arrays.asList(thArr));
    }

    public static void a(com.bumptech.glide.d dVar, Throwable th2, String str) {
        dVar.i(str).i(th2).i('\n');
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            dVar.i("\t\tat ").i(stackTraceElement).i('\n');
        }
        if (th2.getCause() != null) {
            dVar.i("\tCaused by: ");
            a(dVar, th2.getCause(), "");
        }
    }

    public final void b(com.bumptech.glide.d dVar) {
        dVar.i(this).i("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            dVar.i("\tat ").i(stackTraceElement).i("\n");
        }
        int i10 = 1;
        for (Throwable th2 : this.f18940a) {
            dVar.i("  ComposedException ").i(Integer.valueOf(i10)).i(" :\n");
            a(dVar, th2, "\t");
            i10++;
        }
        dVar.i("\n");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        int i10;
        try {
            if (this.f18942c == null) {
                String property = System.getProperty("line.separator");
                if (this.f18940a.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Multiple exceptions (");
                    sb2.append(this.f18940a.size());
                    sb2.append(")");
                    sb2.append(property);
                    for (Throwable th2 : this.f18940a) {
                        int i11 = 0;
                        while (true) {
                            if (th2 != null) {
                                for (int i12 = 0; i12 < i11; i12++) {
                                    sb2.append("  ");
                                }
                                sb2.append("|-- ");
                                sb2.append(th2.getClass().getCanonicalName());
                                sb2.append(": ");
                                String message = th2.getMessage();
                                if (message == null || !message.contains(property)) {
                                    sb2.append(message);
                                    sb2.append(property);
                                } else {
                                    sb2.append(property);
                                    for (String str : message.split(property)) {
                                        for (int i13 = 0; i13 < i11 + 2; i13++) {
                                            sb2.append("  ");
                                        }
                                        sb2.append(str);
                                        sb2.append(property);
                                    }
                                }
                                int i14 = 0;
                                while (true) {
                                    i10 = i11 + 2;
                                    if (i14 >= i10) {
                                        break;
                                    }
                                    sb2.append("  ");
                                    i14++;
                                }
                                StackTraceElement[] stackTrace = th2.getStackTrace();
                                if (stackTrace.length > 0) {
                                    sb2.append("at ");
                                    sb2.append(stackTrace[0]);
                                    sb2.append(property);
                                }
                                if (identityHashMap.containsKey(th2)) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        for (int i15 = 0; i15 < i10; i15++) {
                                            sb2.append("  ");
                                        }
                                        sb2.append("|-- ");
                                        sb2.append("(cause not expanded again) ");
                                        sb2.append(cause.getClass().getCanonicalName());
                                        sb2.append(": ");
                                        sb2.append(cause.getMessage());
                                        sb2.append(property);
                                    }
                                } else {
                                    identityHashMap.put(th2, Boolean.TRUE);
                                    th2 = th2.getCause();
                                    i11++;
                                }
                            }
                        }
                    }
                    this.f18942c = new C0000a(sb2.toString().trim());
                } else {
                    this.f18942c = (Throwable) this.f18940a.get(0);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return this.f18942c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f18941b;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        b(new b(0, printStream));
    }

    public a(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Throwable th2 = (Throwable) it.next();
                if (th2 instanceof a) {
                    linkedHashSet.addAll(((a) th2).f18940a);
                } else if (th2 != null) {
                    linkedHashSet.add(th2);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List unmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.f18940a = unmodifiableList;
            this.f18941b = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        b(new b(1, printWriter));
    }
}
