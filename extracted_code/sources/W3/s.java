package W3;

import V3.L;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.NavBackStackEntryState;
import e4.C3180b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.C4073c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class s extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17505c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f17506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Context context, int i10) {
        super(1);
        this.f17505c = i10;
        this.f17506d = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f17505c) {
            case 0:
                Bundle bundle = (Bundle) obj;
                L f6 = Ol.d.f(this.f17506d);
                LinkedHashMap linkedHashMap = f6.n;
                if (bundle != null) {
                    bundle.setClassLoader(f6.f16712a.getClassLoader());
                    f6.f16715d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    f6.f16716e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            f6.m.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                            i10++;
                            i11++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        for (String id2 : stringArrayList2) {
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + id2);
                            if (parcelableArray != null) {
                                Intrinsics.c(id2, "id");
                                kotlin.collections.m mVar = new kotlin.collections.m(parcelableArray.length);
                                C4073c g8 = kotlin.jvm.internal.A.g(parcelableArray);
                                while (g8.hasNext()) {
                                    Parcelable parcelable = (Parcelable) g8.next();
                                    Intrinsics.b(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                                    mVar.addLast((NavBackStackEntryState) parcelable);
                                }
                                linkedHashMap.put(id2, mVar);
                            }
                        }
                    }
                    f6.f16717f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return f6;
            default:
                Context it = (Context) obj;
                Intrinsics.d(it, "it");
                return new C3180b(this.f17506d, 0);
        }
    }
}
