package F6;

import Y6.m;
import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f4990d;

    /* renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f4991e;

    /* renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f4992f;

    /* renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f4993g;

    /* renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f4994h;

    /* renamed from: a, reason: collision with root package name */
    public final e f4995a = new e(1);

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4996b = new io.sentry.internal.debugmeta.b(7);

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f4997c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f4990d = configArr;
        f4991e = configArr;
        f4992f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f4993g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f4994h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap d7 = d(bitmap.getConfig());
        Integer num2 = (Integer) d7.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                d7.remove(num);
                return;
            } else {
                d7.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(m.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int d7 = m.d(config) * i10 * i11;
        e eVar = this.f4995a;
        h hVar = (h) ((ArrayDeque) eVar.f1059a).poll();
        if (hVar == null) {
            hVar = eVar.b3();
        }
        j jVar = (j) hVar;
        jVar.f4988b = d7;
        jVar.f4989c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f4991e;
        } else {
            int i12 = i.f4986a[config.ordinal()];
            configArr = i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? new Bitmap.Config[]{config} : f4994h : f4993g : f4992f : f4990d;
        }
        int length = configArr.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i13];
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(d7));
            if (num == null || num.intValue() > d7 * 8) {
                i13++;
            } else if (num.intValue() != d7 || (config2 != null ? !config2.equals(config) : config != null)) {
                eVar.F2(jVar);
                int intValue = num.intValue();
                h hVar2 = (h) ((ArrayDeque) eVar.f1059a).poll();
                if (hVar2 == null) {
                    hVar2 = eVar.b3();
                }
                jVar = (j) hVar2;
                jVar.f4988b = intValue;
                jVar.f4989c = config2;
            }
        }
        Bitmap bitmap = (Bitmap) this.f4996b.G(jVar);
        if (bitmap != null) {
            a(Integer.valueOf(jVar.f4988b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap hashMap = this.f4997c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int c2 = m.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        e eVar = this.f4995a;
        h hVar = (h) ((ArrayDeque) eVar.f1059a).poll();
        if (hVar == null) {
            hVar = eVar.b3();
        }
        j jVar = (j) hVar;
        jVar.f4988b = c2;
        jVar.f4989c = config;
        this.f4996b.J(jVar, bitmap);
        NavigableMap d7 = d(bitmap.getConfig());
        Integer num = (Integer) d7.get(Integer.valueOf(jVar.f4988b));
        d7.put(Integer.valueOf(jVar.f4988b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder m = j0.f.m("SizeConfigStrategy{groupedMap=");
        m.append(this.f4996b);
        m.append(", sortedSizes=(");
        HashMap hashMap = this.f4997c;
        for (Map.Entry entry : hashMap.entrySet()) {
            m.append(entry.getKey());
            m.append('[');
            m.append(entry.getValue());
            m.append("], ");
        }
        if (!hashMap.isEmpty()) {
            m.replace(m.length() - 2, m.length(), "");
        }
        m.append(")}");
        return m.toString();
    }
}
