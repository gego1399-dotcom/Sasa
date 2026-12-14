package C5;

import androidx.room.I;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.braze.managers.m0;
import com.braze.storage.ICardStorageProvider;
import f2.C3252b;
import f2.C3255e;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2607b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2608c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2610e;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f2606a = i10;
        this.f2607b = obj;
        this.f2608c = obj2;
        this.f2609d = obj3;
        this.f2610e = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$58;
        Object obj2;
        switch (this.f2606a) {
            case 0:
                onMethodCall$lambda$58 = BrazePlugin.onMethodCall$lambda$58((Double) this.f2607b, (Double) this.f2608c, (Double) this.f2609d, (Double) this.f2610e, (BrazeUser) obj);
                return onMethodCall$lambda$58;
            case 1:
                return com.braze.models.h.a((m0) this.f2607b, (ICardStorageProvider) this.f2608c, (com.braze.analytics.b) this.f2609d, (JSONArray) this.f2610e, obj);
            default:
                xe.g gVar = (xe.g) this.f2607b;
                String str = (String) this.f2608c;
                String str2 = (String) this.f2609d;
                C3255e c3255e = (C3255e) this.f2610e;
                C3252b c3252b = (C3252b) obj;
                if (((String) I.h1(c3252b, xe.g.f57534d, "")).equals(str)) {
                    C3255e c2 = gVar.c(c3252b, str);
                    if (c2 != null && !c2.f44413a.equals(str2)) {
                        synchronized (gVar) {
                            gVar.d(c3252b, str);
                            HashSet hashSet = new HashSet((Collection) I.h1(c3252b, c3255e, new HashSet()));
                            hashSet.add(str);
                            c3252b.g(c3255e, hashSet);
                        }
                    }
                    return null;
                }
                C3255e c3255e2 = xe.g.f57533c;
                long longValue = ((Long) I.h1(c3252b, c3255e2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    synchronized (gVar) {
                        try {
                            long longValue2 = ((Long) I.h1(c3252b, c3255e2, 0L)).longValue();
                            String str3 = "";
                            Set hashSet2 = new HashSet();
                            String str4 = null;
                            for (Map.Entry entry : c3252b.a().entrySet()) {
                                if (entry.getValue() instanceof Set) {
                                    Set<String> set = (Set) entry.getValue();
                                    for (String str5 : set) {
                                        if (str4 != null && str4.compareTo(str5) <= 0) {
                                        }
                                        str3 = ((C3255e) entry.getKey()).f44413a;
                                        str4 = str5;
                                        hashSet2 = set;
                                    }
                                }
                            }
                            obj2 = null;
                            HashSet hashSet3 = new HashSet(hashSet2);
                            hashSet3.remove(str4);
                            c3252b.g(za.f.z0(str3), hashSet3);
                            longValue = longValue2 - 1;
                            c3252b.f(xe.g.f57533c, Long.valueOf(longValue));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) I.h1(c3252b, c3255e, new HashSet()));
                hashSet4.add(str);
                c3252b.g(c3255e, hashSet4);
                c3252b.f(xe.g.f57533c, Long.valueOf(longValue + 1));
                c3252b.f(xe.g.f57534d, str);
                return obj2;
        }
    }
}
