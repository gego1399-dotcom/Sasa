package io.sentry.util;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class h implements ObjectReader {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f49611a;

    public h(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f49611a = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    @Override // io.sentry.ObjectReader
    public final Object C0(ILogger iLogger, E e10) {
        ArrayDeque arrayDeque = this.f49611a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        if (iLogger != null) {
            return e10.deserialize(this, iLogger);
        }
        arrayDeque.removeLast();
        return value;
    }

    @Override // io.sentry.ObjectReader
    public final void D() {
        ArrayDeque arrayDeque = this.f49611a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            arrayDeque.addLast((Map.Entry) it.next());
        }
    }

    @Override // io.sentry.ObjectReader
    public final void E(boolean z5) {
    }

    @Override // io.sentry.ObjectReader
    public final void F() {
        ArrayDeque arrayDeque = this.f49611a;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader
    public final void I0() {
        ArrayDeque arrayDeque = this.f49611a;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader
    public final void N() {
        ArrayDeque arrayDeque = this.f49611a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        arrayDeque.removeLast();
    }

    @Override // io.sentry.ObjectReader
    public final void N0() {
        ArrayDeque arrayDeque = this.f49611a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            arrayDeque.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // io.sentry.ObjectReader
    public final void P(ILogger iLogger, AbstractMap abstractMap, String str) {
        int size = this.f49611a.size();
        try {
            abstractMap.put(str, a());
        } catch (Exception e10) {
            iLogger.h(SentryLevel.ERROR, e10, "Error deserializing unknown key: %s", str);
            b(size);
        }
    }

    @Override // io.sentry.ObjectReader
    public final Float S1() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return Float.valueOf(((Number) a2).floatValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final TimeZone U(ILogger iLogger) {
        String str = (String) a();
        if (str != null) {
            return TimeZone.getTimeZone(str);
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String W0() {
        String str = (String) a();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    @Override // io.sentry.ObjectReader
    public final Object W1() {
        return a();
    }

    public final Object a() {
        try {
            ArrayDeque arrayDeque = this.f49611a;
            Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
            if (entry == null) {
                return null;
            }
            Object value = entry.getValue();
            arrayDeque.removeLast();
            return value;
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    public final void b(int i10) {
        while (true) {
            ArrayDeque arrayDeque = this.f49611a;
            if (arrayDeque.isEmpty() || arrayDeque.size() < i10) {
                return;
            } else {
                arrayDeque.removeLast();
            }
        }
    }

    @Override // io.sentry.ObjectReader
    public final Integer c1() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return Integer.valueOf(((Number) a2).intValue());
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49611a.clear();
    }

    @Override // io.sentry.ObjectReader
    public final ArrayList f2(ILogger iLogger, E e10) {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (a() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            N0();
            ArrayList arrayList = new ArrayList();
            while (peek() != io.sentry.vendor.gson.stream.b.END_ARRAY) {
                int size = this.f49611a.size();
                try {
                    arrayList.add(e10.deserialize(this, iLogger));
                } catch (Exception e11) {
                    iLogger.j(SentryLevel.WARNING, "Failed to deserialize object in list.", e11);
                    b(size);
                }
            }
            I0();
            return arrayList;
        } catch (Exception e12) {
            throw new IOException(e12);
        }
    }

    @Override // io.sentry.ObjectReader
    public final boolean hasNext() {
        return !this.f49611a.isEmpty();
    }

    @Override // io.sentry.ObjectReader
    public final Long i1() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return Long.valueOf(((Number) a2).longValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final Double k0() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return Double.valueOf(((Number) a2).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String l0() {
        Map.Entry entry = (Map.Entry) this.f49611a.peekLast();
        if (entry != null && entry.getKey() != null) {
            return (String) entry.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // io.sentry.ObjectReader
    public final double nextDouble() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return ((Number) a2).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.ObjectReader
    public final float nextFloat() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return ((Number) a2).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.ObjectReader
    public final int nextInt() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return ((Number) a2).intValue();
        }
        throw new IOException("Expected int");
    }

    @Override // io.sentry.ObjectReader
    public final long nextLong() {
        Object a2 = a();
        if (a2 instanceof Number) {
            return ((Number) a2).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // io.sentry.ObjectReader
    public final io.sentry.vendor.gson.stream.b peek() {
        Map.Entry entry;
        ArrayDeque arrayDeque = this.f49611a;
        if (!arrayDeque.isEmpty() && (entry = (Map.Entry) arrayDeque.peekLast()) != null) {
            if (entry.getKey() != null) {
                return io.sentry.vendor.gson.stream.b.NAME;
            }
            Object value = entry.getValue();
            return value instanceof Map ? io.sentry.vendor.gson.stream.b.BEGIN_OBJECT : value instanceof List ? io.sentry.vendor.gson.stream.b.BEGIN_ARRAY : value instanceof String ? io.sentry.vendor.gson.stream.b.STRING : value instanceof Number ? io.sentry.vendor.gson.stream.b.NUMBER : value instanceof Boolean ? io.sentry.vendor.gson.stream.b.BOOLEAN : value instanceof io.sentry.vendor.gson.stream.b ? (io.sentry.vendor.gson.stream.b) value : io.sentry.vendor.gson.stream.b.END_DOCUMENT;
        }
        return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
    }

    @Override // io.sentry.ObjectReader
    public final Date q0(ILogger iLogger) {
        return ObjectReader.J0((String) a(), iLogger);
    }

    @Override // io.sentry.ObjectReader
    public final String q1() {
        return (String) a();
    }

    @Override // io.sentry.ObjectReader
    public final HashMap t1(ILogger iLogger, E e10) {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (a() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            D();
            HashMap hashMap = new HashMap();
            if (peek() == io.sentry.vendor.gson.stream.b.NAME) {
                while (true) {
                    String l02 = l0();
                    int size = this.f49611a.size();
                    try {
                        hashMap.put(l02, e10.deserialize(this, iLogger));
                    } catch (Exception e11) {
                        iLogger.j(SentryLevel.WARNING, "Failed to deserialize object in map.", e11);
                        b(size);
                    }
                    if (peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                }
            }
            F();
            return hashMap;
        } catch (Exception e12) {
            throw new IOException(e12);
        }
    }

    @Override // io.sentry.ObjectReader
    public final Boolean u0() {
        return (Boolean) a();
    }
}
