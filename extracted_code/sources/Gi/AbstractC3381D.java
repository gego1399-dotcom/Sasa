package gi;

import android.content.Context;
import android.util.Base64;
import androidx.room.I;
import b2.InterfaceC1445h;
import e2.C3171b;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gi.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3381D {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f45376a = {kotlin.jvm.internal.w.f50902a.h(new kotlin.jvm.internal.p(AbstractC3381D.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1))};

    /* renamed from: b, reason: collision with root package name */
    public static final C3171b f45377b = I.u1("FlutterSharedPreferences", null, null, null, 14);

    public static final InterfaceC1445h a(Context context) {
        Intrinsics.d(context, "<this>");
        return (InterfaceC1445h) f45377b.getValue(context, f45376a[0]);
    }

    public static final boolean b(String key, Object obj, Set set) {
        Intrinsics.d(key, "key");
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(key);
    }

    public static final Object c(Object obj, W4.f fVar) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (!kotlin.text.p.m1(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false)) {
            if (!kotlin.text.p.m1(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu", false)) {
                return obj;
            }
            String substring = str.substring(40);
            Intrinsics.c(substring, "substring(...)");
            return Double.valueOf(Double.parseDouble(substring));
        }
        if (kotlin.text.p.m1(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false)) {
            return obj;
        }
        String listString = str.substring(40);
        Intrinsics.c(listString, "substring(...)");
        fVar.getClass();
        Intrinsics.d(listString, "listString");
        Object readObject = new C3383F(0, new ByteArrayInputStream(Base64.decode(listString, 0))).readObject();
        Intrinsics.b(readObject, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) readObject) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }
}
