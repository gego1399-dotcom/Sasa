package ue;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import se.g;

/* loaded from: classes.dex */
public final class e implements se.e, g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f55488a = true;

    /* renamed from: b, reason: collision with root package name */
    public final JsonWriter f55489b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f55490c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f55491d;

    /* renamed from: e, reason: collision with root package name */
    public final se.d f55492e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f55493f;

    public e(Writer writer, HashMap hashMap, HashMap hashMap2, C4923a c4923a, boolean z5) {
        this.f55489b = new JsonWriter(writer);
        this.f55490c = hashMap;
        this.f55491d = hashMap2;
        this.f55492e = c4923a;
        this.f55493f = z5;
    }

    @Override // se.g
    public final g a(String str) {
        j();
        this.f55489b.value(str);
        return this;
    }

    @Override // se.e
    public final se.e b(se.c cVar, double d7) {
        String str = cVar.f54873a;
        j();
        JsonWriter jsonWriter = this.f55489b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d7);
        return this;
    }

    @Override // se.e
    public final se.e c(se.c cVar, int i10) {
        String str = cVar.f54873a;
        j();
        JsonWriter jsonWriter = this.f55489b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i10);
        return this;
    }

    @Override // se.e
    public final se.e d(se.c cVar, long j10) {
        String str = cVar.f54873a;
        j();
        JsonWriter jsonWriter = this.f55489b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j10);
        return this;
    }

    @Override // se.e
    public final se.e e(se.c cVar, boolean z5) {
        String str = cVar.f54873a;
        j();
        JsonWriter jsonWriter = this.f55489b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z5);
        return this;
    }

    @Override // se.e
    public final se.e f(se.c cVar, Object obj) {
        i(obj, cVar.f54873a);
        return this;
    }

    @Override // se.g
    public final g g(boolean z5) {
        j();
        this.f55489b.value(z5);
        return this;
    }

    public final e h(Object obj) {
        JsonWriter jsonWriter = this.f55489b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new se.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            se.d dVar = (se.d) this.f55490c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            se.f fVar = (se.f) this.f55491d.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f55492e.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof f) {
                int number = ((f) obj).getNumber();
                j();
                jsonWriter.value(number);
                return this;
            }
            String name = ((Enum) obj).name();
            j();
            jsonWriter.value(name);
            return this;
        }
        if (obj instanceof byte[]) {
            j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i10 = 0;
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i10 < length) {
                jsonWriter.value(r6[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                long j10 = jArr[i10];
                j();
                jsonWriter.value(j10);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                jsonWriter.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                jsonWriter.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i10 < length5) {
                h(numberArr[i10]);
                i10++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i10 < length6) {
                h(objArr[i10]);
                i10++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e i(Object obj, String str) {
        boolean z5 = this.f55493f;
        JsonWriter jsonWriter = this.f55489b;
        if (z5) {
            if (obj == null) {
                return this;
            }
            j();
            jsonWriter.name(str);
            h(obj);
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        h(obj);
        return this;
    }

    public final void j() {
        if (!this.f55488a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
