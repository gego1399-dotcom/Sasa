package R2;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class o extends p {

    /* renamed from: l, reason: collision with root package name */
    public static final o f13346l;

    /* renamed from: d, reason: collision with root package name */
    public final List f13347d;

    /* renamed from: e, reason: collision with root package name */
    public final List f13348e;

    /* renamed from: f, reason: collision with root package name */
    public final List f13349f;

    /* renamed from: g, reason: collision with root package name */
    public final List f13350g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.media3.common.b f13351h;

    /* renamed from: i, reason: collision with root package name */
    public final List f13352i;

    /* renamed from: j, reason: collision with root package name */
    public final Map f13353j;

    /* renamed from: k, reason: collision with root package name */
    public final List f13354k;

    static {
        List list = Collections.EMPTY_LIST;
        f13346l = new o("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public o(String str, List list, List list2, List list3, List list4, List list5, List list6, androidx.media3.common.b bVar, List list7, boolean z5, Map map, List list8) {
        super(str, list, z5);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Uri uri = ((n) list2.get(i10)).f13340a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.f13347d = Collections.unmodifiableList(arrayList);
        this.f13348e = Collections.unmodifiableList(list2);
        Collections.unmodifiableList(list3);
        this.f13349f = Collections.unmodifiableList(list4);
        this.f13350g = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.f13351h = bVar;
        this.f13352i = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f13353j = Collections.unmodifiableMap(map);
        this.f13354k = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((m) list.get(i10)).f13337a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(int i10, List list, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 < list2.size()) {
                    StreamKey streamKey = (StreamKey) list2.get(i12);
                    if (streamKey.f21779b == i10 && streamKey.f21780c == i11) {
                        arrayList.add(obj);
                        break;
                    }
                    i12++;
                }
            }
        }
        return arrayList;
    }

    @Override // V2.q
    public final Object a(List list) {
        ArrayList c2 = c(0, this.f13348e, list);
        List list2 = Collections.EMPTY_LIST;
        return new o(this.f13355a, this.f13356b, c2, list2, c(1, this.f13349f, list), c(2, this.f13350g, list), list2, this.f13351h, this.f13352i, this.f13357c, this.f13353j, this.f13354k);
    }
}
