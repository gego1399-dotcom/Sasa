package U;

import P.N;
import P.Z;
import P.y0;
import P4.AbstractC0691j;
import P4.w;
import Q0.InterfaceC0716w;
import a0.AbstractC1069X;
import a0.C1067V;
import a0.C1071Z;
import a7.C1132a;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.textclassifier.TextClassification;
import androidx.room.I;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.braze.enums.DataStoreKey;
import com.braze.push.BrazePushReceiver;
import com.braze.storage.ServerConfigDataStoreProvider$Companion;
import com.braze.storage.y1;
import com.braze.support.BrazeImageUtils;
import com.braze.support.IntentUtils;
import com.braze.support.WebContentUtils;
import com.checkout.address.AddressComponent;
import com.checkout.address.model.AddressEditState;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.deliveryhero.perseus.hits.PerseusWorker;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d1.C2836g;
import d1.C2843n;
import d1.L;
import dl.G;
import dl.H;
import dl.J;
import f.C3227c;
import fa.ViewTreeObserverOnGlobalLayoutListenerC3289d;
import h0.C3513y;
import h0.H0;
import h0.InterfaceC3475b0;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import y.C5253K;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15940a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15941b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15942c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f15940a = i10;
        this.f15941b = obj;
        this.f15942c = obj2;
    }

    /* JADX WARN: Type inference failed for: r6v9, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String handlePush$lambda$3;
        long j10;
        y0 d7;
        Z z5;
        C2836g c2836g;
        C1132a a2;
        String migrateBlocklistedList$lambda$4;
        String localBitmap$lambda$13;
        String remoteBitmap$lambda$20;
        String remoteBitmap$lambda$21;
        String addComponentAndSendBroadcast$lambda$2$lambda$1;
        String unpackZipIntoDirectory$lambda$11;
        PerseusWorker worker_delegate$lambda$0;
        int collectionSizeOrDefault;
        int i10 = this.f15940a;
        int i11 = 8;
        Object obj = this.f15942c;
        Object obj2 = this.f15941b;
        switch (i10) {
            case 0:
                return new q1.n(q1.o.g(((W.e) obj2).O((InterfaceC0716w) ((Function0) obj).invoke())));
            case 1:
                ((S.d) obj2).f14622d.invoke((S.g) obj);
                return Unit.INSTANCE;
            case 2:
                Context context = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    Qf.b.q(activity);
                } else {
                    activity.send();
                }
                return Unit.INSTANCE;
            case 3:
                handlePush$lambda$3 = BrazePushReceiver.Companion.handlePush$lambda$3((String) obj2, (Intent) obj);
                return handlePush$lambda$3;
            case 4:
                return (PaymentMethodComponent) y.o((PaymentMethodName) obj, ((W7.k) obj2).f17649B);
            case 5:
                return Boolean.valueOf(((Jf.b) obj2).f8489a && ((Boolean) ((W7.k) obj).f17657J.getValue()).booleanValue());
            case 6:
                w wVar = (w) obj2;
                WorkDatabase workDatabase = wVar.f12332c;
                Intrinsics.c(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new T2.p(i11, wVar, (UUID) obj));
                AbstractC0691j.b(wVar.f12331b, wVar.f12332c, wVar.f12334e);
                return Unit.INSTANCE;
            case 7:
                return com.braze.requests.framework.queue.c.a((com.braze.requests.f) obj2, (com.braze.requests.framework.h) obj);
            case 8:
                J.x((G) obj2, null, H.f42935d, new C1071Z(0, null, (Cj.i) obj), 1);
                return Unit.INSTANCE;
            case 9:
                C1067V c1067v = (C1067V) obj2;
                long j11 = ((q1.r) ((InterfaceC3475b0) obj).getValue()).f54258a;
                C5364b k10 = c1067v.k();
                long j12 = 9205357640488583168L;
                if (k10 != null) {
                    long j13 = k10.f58658a;
                    C2836g n = c1067v.n();
                    if (n != null && n.f41673b.length() != 0) {
                        N n3 = (N) ((H0) c1067v.f19495q).getValue();
                        int i12 = n3 == null ? -1 : AbstractC1069X.f19506a[n3.ordinal()];
                        if (i12 != -1) {
                            if (i12 == 1 || i12 == 2) {
                                long j14 = c1067v.o().f46638b;
                                int i13 = L.f41646c;
                                j10 = j14 >> 32;
                            } else {
                                if (i12 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long j15 = c1067v.o().f46638b;
                                int i14 = L.f41646c;
                                j10 = j15 & 4294967295L;
                            }
                            int i15 = (int) j10;
                            Z z6 = c1067v.f19484d;
                            if (z6 != null && (d7 = z6.d()) != null && (z5 = c1067v.f19484d) != null && (c2836g = z5.f11750a.f11828a) != null) {
                                int U10 = I.U(c1067v.f19482b.r(i15), 0, c2836g.f41673b.length());
                                float intBitsToFloat = Float.intBitsToFloat((int) (d7.d(j13) >> 32));
                                d1.J j16 = d7.f11994a;
                                C2843n c2843n = j16.f41636b;
                                int d8 = c2843n.d(U10);
                                float d10 = j16.d(d8);
                                float e10 = j16.e(d8);
                                float T7 = I.T(intBitsToFloat, Math.min(d10, e10), Math.max(d10, e10));
                                if (q1.r.a(j11, 0L) || Math.abs(intBitsToFloat - T7) <= ((int) (j11 >> 32)) / 2) {
                                    float f6 = c2843n.f(d8);
                                    j12 = (Float.floatToRawIntBits(T7) << 32) | (Float.floatToRawIntBits(((c2843n.b(d8) - f6) / 2) + f6) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new C5364b(j12);
            case 10:
                a2 = AddressComponent.a((AddressComponentConfig) obj2, (AddressComponent) obj);
                return a2;
            case 11:
                migrateBlocklistedList$lambda$4 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$4((DataStoreKey) obj2, (ArrayList) obj);
                return migrateBlocklistedList$lambda$4;
            case 12:
                return com.braze.storage.p.a((Set) obj2, (Set) obj);
            case 13:
                return com.braze.storage.p.a((Ref.ObjectRef) obj2, (com.braze.storage.p) obj);
            case 14:
                return com.braze.storage.u.a((Map) obj2, (Set) obj);
            case 15:
                return y1.a((String) obj2, (Set) obj);
            case 16:
                localBitmap$lambda$13 = BrazeImageUtils.getLocalBitmap$lambda$13((Uri) obj2, (BitmapFactory.Options) obj);
                return localBitmap$lambda$13;
            case 17:
                remoteBitmap$lambda$20 = BrazeImageUtils.getRemoteBitmap$lambda$20((URL) obj2, (BitmapFactory.Options) obj);
                return remoteBitmap$lambda$20;
            case 18:
                remoteBitmap$lambda$21 = BrazeImageUtils.getRemoteBitmap$lambda$21((String) obj2, (Exception) obj);
                return remoteBitmap$lambda$21;
            case 19:
                addComponentAndSendBroadcast$lambda$2$lambda$1 = IntentUtils.addComponentAndSendBroadcast$lambda$2$lambda$1((ComponentName) obj2, (Intent) obj);
                return addComponentAndSendBroadcast$lambda$2$lambda$1;
            case 20:
                unpackZipIntoDirectory$lambda$11 = WebContentUtils.unpackZipIntoDirectory$lambda$11((File) obj2, (String) obj);
                return unpackZipIntoDirectory$lambda$11;
            case 21:
                worker_delegate$lambda$0 = com.deliveryhero.perseus.PerseusWorker.worker_delegate$lambda$0((Context) obj2, (WorkerParameters) obj);
                return worker_delegate$lambda$0;
            case 22:
                J8.a aVar = (J8.a) obj2;
                Context context2 = (Context) obj;
                if (aVar != null) {
                    Intrinsics.d(context2, "context");
                    Activity a10 = Q8.b.a(context2);
                    if (a10 != null) {
                        WeakReference weakReference = aVar.f8277b;
                        if ((weakReference != null ? (Activity) weakReference.get() : null) != a10) {
                            aVar.f8277b = new WeakReference(a10);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 23:
                return com.braze.triggers.actions.g.a((com.braze.triggers.actions.g) obj2, (com.braze.triggers.events.b) obj);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ((C3227c) obj2).f44256d = (Function2) obj;
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                L8.a aVar2 = (L8.a) obj;
                List<AddressField> fields = ((AddressEditState) obj2).getFields();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(fields, 10);
                int l10 = z.l(collectionSizeOrDefault);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                for (AddressField addressField : fields) {
                    Pair pair = new Pair(addressField.getName(), aVar2.a(addressField));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((View) obj2).getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC3289d) obj);
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.triggers.managers.a.a((com.braze.triggers.actions.a) obj2, (String) obj);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.triggers.managers.b.a((String) obj2, (Map) obj);
            default:
                C5253K c5253k = (C5253K) obj2;
                C3513y c3513y = (C3513y) obj;
                Object[] objArr = c5253k.f57877b;
                long[] jArr = c5253k.f57876a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j17 = jArr[i16];
                        if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8 - ((~(i16 - length)) >>> 31);
                            for (int i18 = 0; i18 < i17; i18++) {
                                if ((255 & j17) < 128) {
                                    c3513y.A(objArr[(i16 << 3) + i18]);
                                }
                                j17 >>= 8;
                            }
                            if (i17 != 8) {
                            }
                        }
                        if (i16 != length) {
                            i16++;
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l(G g8, Function1 function1) {
        this.f15940a = 8;
        this.f15941b = g8;
        this.f15942c = (Cj.i) function1;
    }
}
