package dc;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzbk;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: dc.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2938v {

    /* renamed from: a, reason: collision with root package name */
    public final Map f42274a;

    /* renamed from: b, reason: collision with root package name */
    public final List f42275b;

    /* renamed from: c, reason: collision with root package name */
    public final long f42276c;

    /* renamed from: d, reason: collision with root package name */
    public final long f42277d;

    /* renamed from: e, reason: collision with root package name */
    public final int f42278e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f42279f;

    /* renamed from: g, reason: collision with root package name */
    public final String f42280g;

    public C2938v(B.O0 o02, HashMap hashMap, long j10, boolean z5) {
        this(o02, hashMap, j10, z5, 0L, 0, null);
    }

    public static String a(B.O0 o02, Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        if (obj2.startsWith(ContainerUtils.FIELD_DELIMITER)) {
            obj2 = obj2.substring(1);
        }
        int length = obj2.length();
        if (length > 256) {
            obj2 = obj2.substring(0, 256);
            o02.R2("Hit param name is too long and will be trimmed", Integer.valueOf(length), obj2);
        }
        if (TextUtils.isEmpty(obj2)) {
            return null;
        }
        return obj2;
    }

    public static String b(B.O0 o02, Object obj) {
        String obj2 = obj == null ? "" : obj.toString();
        int length = obj2.length();
        if (length <= 8192) {
            return obj2;
        }
        String substring = obj2.substring(0, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        o02.R2("Hit param value is too long and will be trimmed", Integer.valueOf(length), substring);
        return substring;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ht=");
        sb2.append(this.f42277d);
        long j10 = this.f42276c;
        if (j10 != 0) {
            sb2.append(", dbId=");
            sb2.append(j10);
        }
        int i10 = this.f42278e;
        if (i10 != 0) {
            sb2.append(", appUID=");
            sb2.append(i10);
        }
        Map map = this.f42274a;
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            String str = (String) obj;
            sb2.append(", ");
            sb2.append(str);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append((String) map.get(str));
        }
        return sb2.toString();
    }

    public C2938v(B.O0 o02, Map map, long j10, boolean z5, long j11, int i10, List list) {
        String str;
        String a2;
        String a10;
        Preconditions.checkNotNull(o02);
        Preconditions.checkNotNull(map);
        this.f42277d = j10;
        this.f42279f = z5;
        this.f42276c = j11;
        this.f42278e = i10;
        this.f42275b = list != null ? list : Collections.EMPTY_LIST;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzbk zzbkVar = (zzbk) it.next();
                if ("appendVersion".equals(zzbkVar.f29484a)) {
                    str = zzbkVar.f29486c;
                    break;
                }
            }
        }
        str = null;
        this.f42280g = TextUtils.isEmpty(str) ? null : str;
        HashMap hashMap = new HashMap();
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            if ((key != null ? key.toString().startsWith(ContainerUtils.FIELD_DELIMITER) : false) && (a10 = a(o02, entry.getKey())) != null) {
                hashMap.put(a10, b(o02, entry.getValue()));
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key2 = entry2.getKey();
            if (!(key2 == null ? false : key2.toString().startsWith(ContainerUtils.FIELD_DELIMITER)) && (a2 = a(o02, entry2.getKey())) != null) {
                hashMap.put(a2, b(o02, entry2.getValue()));
            }
        }
        if (!TextUtils.isEmpty(this.f42280g)) {
            AbstractC2931r0.x("_v", this.f42280g, hashMap);
            if (this.f42280g.equals("ma4.0.0") || this.f42280g.equals("ma4.0.1")) {
                hashMap.remove("adid");
            }
        }
        this.f42274a = Collections.unmodifiableMap(hashMap);
    }
}
