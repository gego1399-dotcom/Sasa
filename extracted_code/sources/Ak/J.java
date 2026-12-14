package Ak;

import androidx.datastore.preferences.protobuf.c0;
import com.google.android.gms.internal.measurement.V0;
import com.google.android.gms.internal.measurement.l9;
import com.google.protobuf.A0;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import y.C5260c;
import y.C5263f;

/* loaded from: classes4.dex */
public class J extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f876b;

    public /* synthetic */ J(int i10, Object obj) {
        this.f875a = i10;
        this.f876b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f875a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((D) this.f876b).e((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((c0) this.f876b).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((V0) this.f876b).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            case 3:
            default:
                return super.add(obj);
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                if (contains(entry4)) {
                    return false;
                }
                ((A0) this.f876b).put((Comparable) entry4.getKey(), entry4.getValue());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f875a) {
            case 0:
                ((D) this.f876b).clear();
                break;
            case 1:
                ((c0) this.f876b).clear();
                break;
            case 2:
                ((V0) this.f876b).clear();
                break;
            case 3:
            default:
                super.clear();
                break;
            case 4:
                ((A0) this.f876b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f875a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((D) this.f876b).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((c0) this.f876b).get(entry2.getKey());
                Object value2 = entry2.getValue();
                return obj3 == value2 || (obj3 != null && obj3.equals(value2));
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((V0) this.f876b).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            case 3:
            default:
                return super.contains(obj);
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj5 = ((A0) this.f876b).get(entry4.getKey());
                Object value4 = entry4.getValue();
                return obj5 == value4 || (obj5 != null && obj5.equals(value4));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f875a) {
            case 0:
                return new I((D) this.f876b, 0);
            case 1:
                return new I((c0) this.f876b, 1);
            case 2:
                return new I((V0) this.f876b);
            case 3:
                return new ae.j(2, this);
            case 4:
                return new I((A0) this.f876b, 3);
            default:
                return new C5260c((C5263f) this.f876b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f875a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((D) this.f876b).remove(entry.getKey());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((c0) this.f876b).remove(entry2.getKey());
                return true;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((V0) this.f876b).remove(entry3.getKey());
                return true;
            case 3:
            default:
                return super.remove(obj);
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                if (!contains(entry4)) {
                    return false;
                }
                ((A0) this.f876b).remove(entry4.getKey());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f875a) {
            case 0:
                return ((D) this.f876b).size();
            case 1:
                return ((c0) this.f876b).size();
            case 2:
                return ((V0) this.f876b).size();
            case 3:
                return ((l9) this.f876b).f30308e;
            case 4:
                return ((A0) this.f876b).size();
            default:
                return ((C5263f) this.f876b).f57902c;
        }
    }
}
