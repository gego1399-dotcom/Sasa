package G6;

import Y6.m;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryLevel;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes3.dex */
public final class c implements ObjectWriter {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f5559a;

    public c(HashMap hashMap) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f5559a = arrayDeque;
        arrayDeque.addLast(hashMap);
    }

    @Override // io.sentry.ObjectWriter
    public void A(String str) {
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter C(Number number) {
        a(number);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter D() {
        this.f5559a.addLast(new HashMap());
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public void E(boolean z5) {
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter F() {
        a(this.f5559a.removeLast());
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter H() {
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public /* bridge */ /* synthetic */ ObjectWriter I(ILogger iLogger, Object obj) {
        f(iLogger, obj);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter L(Boolean bool) {
        a(bool);
        return this;
    }

    public void a(Object obj) {
        ArrayDeque arrayDeque = this.f5559a;
        Object peekLast = arrayDeque.peekLast();
        if (peekLast instanceof List) {
            ((List) peekLast).add(obj);
            return;
        }
        if (!(peekLast instanceof String)) {
            throw new IllegalStateException("Invalid stack state, expected array or string on top");
        }
        String str = (String) arrayDeque.removeLast();
        Object peekLast2 = arrayDeque.peekLast();
        if (peekLast2 == null) {
            throw new IllegalStateException("Stack is empty.");
        }
        if (!(peekLast2 instanceof Map)) {
            throw new IllegalStateException("Stack element is not a Map.");
        }
        ((Map) peekLast2).put(str, obj);
    }

    public synchronized void b(B6.c cVar) {
        cVar.f1643b = null;
        cVar.f1644c = null;
        this.f5559a.offer(cVar);
    }

    public void c(ILogger iLogger, Collection collection) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = this.f5559a;
        arrayDeque.add(arrayList);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f(iLogger, it.next());
        }
        a(arrayDeque.removeLast());
    }

    public void d(ILogger iLogger, Map map) {
        HashMap hashMap = new HashMap();
        ArrayDeque arrayDeque = this.f5559a;
        arrayDeque.addLast(hashMap);
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                arrayDeque.add((String) obj);
                f(iLogger, map.get(obj));
            }
        }
        a(arrayDeque.removeLast());
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter e(long j10) {
        a(Long.valueOf(j10));
        return this;
    }

    public void f(ILogger iLogger, Object obj) {
        if (obj == null) {
            a(null);
            return;
        }
        if (obj instanceof Character) {
            a(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            a((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            a((Boolean) obj);
            return;
        }
        if (obj instanceof Number) {
            a((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                a(Vb.c.F(((Date) obj).getTime()));
                return;
            } catch (Exception e10) {
                iLogger.j(SentryLevel.ERROR, "Error when serializing Date", e10);
                a(null);
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                a(((TimeZone) obj).getID());
                return;
            } catch (Exception e11) {
                iLogger.j(SentryLevel.ERROR, "Error when serializing TimeZone", e11);
                a(null);
                return;
            }
        }
        if (obj instanceof P) {
            ((P) obj).serialize(this, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            c(iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            c(iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            d(iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            a(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            c(iLogger, io.sentry.util.e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            a(Boolean.valueOf(((AtomicBoolean) obj).get()));
            return;
        }
        if (obj instanceof URI) {
            a(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            a(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            a(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            a(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            d(iLogger, io.sentry.util.e.b((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            a(obj.toString());
        } else {
            iLogger.n(SentryLevel.WARNING, "Failed serializing unknown object.", obj);
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter g(double d7) {
        a(Double.valueOf(d7));
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter i(boolean z5) {
        a(Boolean.valueOf(z5));
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter q(String str) {
        this.f5559a.add(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter u(String str) {
        a(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public String w() {
        return null;
    }

    public c(int i10) {
        switch (i10) {
            case 1:
                char[] cArr = m.f18683a;
                this.f5559a = new ArrayDeque(0);
                break;
            default:
                this.f5559a = new ArrayDeque();
                break;
        }
    }
}
