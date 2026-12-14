package Ch;

import A0.x;
import B.M;
import C2.InterfaceC0214g;
import C2.InterfaceC0220m;
import C2.P;
import C2.y;
import D2.t;
import E6.v;
import Em.ExecutorC0296a;
import G2.k;
import H3.i;
import Ha.h;
import I2.C;
import I2.C0486d;
import I2.I;
import Od.j;
import R1.E0;
import R1.H0;
import R1.InterfaceC0779x;
import U1.g;
import V2.m;
import android.util.Log;
import android.view.View;
import c3.C1575t;
import c3.C1580y;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.identity.zzek;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.shakebugs.shake.privacy.NotificationEventEditor;
import com.shakebugs.shake.privacy.NotificationEventsFilter;
import hd.E;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import k3.AbstractC4011b;
import k3.F;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import tc.AbstractC4875k;
import tc.C4881q;
import tc.InterfaceC4867c;
import tc.InterfaceC4870f;
import vi.C5066c;
import z2.D;
import z2.G;
import z2.K;
import z2.W;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements OnSuccessListener, InterfaceC4870f, NotificationEventsFilter, InterfaceC0214g, InterfaceC0220m, h, InterfaceC4867c, t, Sh.c, InterfaceC0779x, k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2727a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2728b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f2727a = i10;
        this.f2728b = obj;
    }

    @Override // R1.InterfaceC0779x
    public H0 C(H0 h02, View view) {
        g gVar = (g) this.f2728b;
        ArrayList arrayList = gVar.f15999b;
        E0 e02 = h02.f13098a;
        I1.b b7 = I1.b.b(e02.i(519), e02.i(64));
        I1.b b8 = I1.b.b(e02.j(519), e02.j(64));
        if (!b7.equals(gVar.f16000c) || !b8.equals(gVar.f16001d)) {
            gVar.f16000c = b7;
            gVar.f16001d = b8;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                U1.c cVar = (U1.c) arrayList.get(size);
                cVar.f15987c = b7;
                cVar.f15988d = b8;
                cVar.c();
            }
        }
        return h02;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0166 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00c7  */
    @Override // Ha.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.io.File r19) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ch.d.a(java.io.File):void");
    }

    @Override // C2.InterfaceC0214g
    public void accept(Object obj) {
        switch (this.f2727a) {
            case 4:
                i iVar = (i) this.f2728b;
                H3.b bVar = (H3.b) obj;
                H3.h hVar = new H3.h(bVar.f6126b, v.u(bVar.f6127c, bVar.f6125a));
                iVar.f6140c.add(hVar);
                long j10 = iVar.f6147j;
                if (j10 == -9223372036854775807L || bVar.f6128d >= j10) {
                    iVar.f(hVar);
                    break;
                }
                break;
            default:
                ((E) this.f2728b).b((H3.b) obj);
                break;
        }
    }

    @Override // G2.k
    public void b(long j10, long j11, long j12) {
        V2.t tVar = (V2.t) this.f2728b;
        if (tVar.f16527e == null) {
            return;
        }
        float U10 = (j10 == -1 || j10 == 0) ? -1.0f : P.U(j11, j10);
        m mVar = tVar.f16527e;
        mVar.getClass();
        mVar.b(j10, j11, U10);
    }

    @Override // D2.t
    public void c(long j10, y yVar) {
        switch (this.f2727a) {
            case 23:
                AbstractC4011b.d(j10, yVar, (F[]) ((com.google.android.gms.auth.api.signin.internal.i) this.f2728b).f28678c);
                break;
            default:
                AbstractC4011b.e(j10, yVar, (F[]) ((C5066c) this.f2728b).f56857c);
                break;
        }
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        boolean z5;
        switch (this.f2727a) {
            case 19:
                ((Ud.c) this.f2728b).getClass();
                if (task.m()) {
                    Od.b bVar = (Od.b) task.j();
                    bVar.d();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    File c2 = bVar.c();
                    z5 = true;
                    if (c2.delete()) {
                        c2.getPath();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                    } else {
                        Log.w("FirebaseCrashlytics", "Crashlytics could not delete report file: " + c2.getPath(), null);
                    }
                } else {
                    Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.i());
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 20:
                ((CountDownLatch) this.f2728b).countDown();
                return null;
            default:
                return (Task) ((j) this.f2728b).call();
        }
    }

    @Override // com.shakebugs.shake.privacy.NotificationEventsFilter, com.shakebugs.shake.privacy.Filter
    public /* bridge */ /* synthetic */ NotificationEventEditor filter(NotificationEventEditor notificationEventEditor) {
        filter(notificationEventEditor);
        return null;
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        switch (this.f2727a) {
            case 7:
                ((K) obj).onPlaylistMetadataChanged(((I) this.f2728b).f6974V);
                break;
            case 8:
                ((K) obj).onTrackSelectionParametersChanged((W) this.f2728b);
                break;
            case 9:
                ((K) obj).onCues((B2.d) this.f2728b);
                break;
            case 10:
                ((K) obj).onMediaMetadataChanged(((C) this.f2728b).f6940a.f6973U);
                break;
            case 11:
                ((K) obj).onMetadata((D) this.f2728b);
                break;
            case 12:
                ((K) obj).onCues((List) this.f2728b);
                break;
            case 13:
            case 14:
            default:
                ((J2.b) obj).getClass();
                break;
            case 15:
                C1580y c1580y = (C1580y) this.f2728b;
                J2.g gVar = (J2.g) ((J2.b) obj);
                gVar.getClass();
                gVar.f8190w = c1580y.f23531a;
                break;
            case 16:
                ((J2.g) ((J2.b) obj)).f8183o = (G) this.f2728b;
                break;
            case 17:
                C0486d c0486d = (C0486d) this.f2728b;
                J2.g gVar2 = (J2.g) ((J2.b) obj);
                gVar2.f8192y += c0486d.f7179g;
                gVar2.f8193z += c0486d.f7177e;
                break;
        }
    }

    @Override // Sh.c
    public void k(Object obj) {
        d dVar = (d) this.f2728b;
        boolean z5 = false;
        if (obj != null) {
            try {
                z5 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e10) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e10);
            }
        }
        ((Dc.c) dVar.f2728b).h(z5);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task it) {
        int collectionSizeOrDefault;
        e eVar = (e) this.f2728b;
        Intrinsics.d(it, "it");
        List list = eVar.f2732d;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Geofence geofence = (Geofence) it3.next();
                    Preconditions.checkArgument(geofence instanceof zzek, "Geofence must be created using Geofence.Builder.");
                    arrayList2.add((zzek) geofence);
                }
                Preconditions.checkArgument(!arrayList2.isEmpty(), "No geofence has been added to this request.");
                GeofencingRequest geofencingRequest = new GeofencingRequest(new ArrayList(arrayList2), 5, null);
                try {
                    GeofencingClient geofencingClient = eVar.f2731c;
                    if (geofencingClient == null) {
                        Intrinsics.k("geofencingClient");
                        throw null;
                    }
                    Task addGeofences = geofencingClient.addGeofences(geofencingRequest, eVar.a());
                    d dVar = new d(2, new M(5, eVar, arrayList));
                    C4881q c4881q = (C4881q) addGeofences;
                    c4881q.getClass();
                    ExecutorC0296a executorC0296a = AbstractC4875k.f55148a;
                    c4881q.f(executorC0296a, dVar);
                    c4881q.e(executorC0296a, new x(10));
                    Intrinsics.checkNotNull(c4881q);
                    return;
                } catch (SecurityException e10) {
                    Log.e("CountryGeofencePlugin", "SecurityException: missing location permission to register geofences", e10);
                    return;
                }
            }
            c cVar = (c) it2.next();
            String str = (String) Preconditions.checkNotNull("country_geofence_notification_identifier_" + cVar.f2717a + ":" + cVar.f2725i, "Request ID can't be set to null");
            double d7 = cVar.f2719c;
            double d8 = cVar.f2720d;
            float f6 = cVar.f2721e;
            boolean z5 = d7 >= -90.0d && d7 <= 90.0d;
            StringBuilder sb2 = new StringBuilder(String.valueOf(d7).length() + 18);
            sb2.append("Invalid latitude: ");
            sb2.append(d7);
            Preconditions.checkArgument(z5, sb2.toString());
            boolean z6 = d8 >= -180.0d && d8 <= 180.0d;
            StringBuilder sb3 = new StringBuilder(String.valueOf(d8).length() + 19);
            sb3.append("Invalid longitude: ");
            sb3.append(d8);
            Preconditions.checkArgument(z6, sb3.toString());
            boolean z10 = f6 > BitmapDescriptorFactory.HUE_RED;
            StringBuilder sb4 = new StringBuilder(String.valueOf(f6).length() + 16);
            sb4.append("Invalid radius: ");
            sb4.append(f6);
            Preconditions.checkArgument(z10, sb4.toString());
            if (str == null) {
                throw new IllegalArgumentException("Request ID not set.");
            }
            if (-1 == Long.MIN_VALUE) {
                throw new IllegalArgumentException("Expiration not set.");
            }
            arrayList.add(new zzek(str, 1, (short) 1, d7, d8, f6, -1L, 0, -1));
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f2727a) {
            case 0:
                ((B9.e) this.f2728b).invoke(obj);
                break;
            default:
                ((M) this.f2728b).invoke(obj);
                break;
        }
    }

    public /* synthetic */ d(J2.a aVar, C1575t c1575t, C1580y c1580y, IOException iOException, boolean z5) {
        this.f2727a = 15;
        this.f2728b = c1580y;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.shakebugs.shake.privacy.NotificationEventsFilter
    public NotificationEventEditor filter(NotificationEventEditor notificationEventEditor) {
        Map map;
        Dg.e eVar = (Dg.e) this.f2728b;
        if (eVar.f3558b != null) {
            NotificationEvent build = notificationEventEditor.build();
            Intrinsics.c(build, "build(...)");
            String valueOf = String.valueOf(build.getId());
            String title = build.getTitle();
            if (title == null) {
                title = "";
            }
            String description = build.getDescription();
            map = kotlin.collections.y.q(new Pair(User.JsonKeys.ID, valueOf), new Pair("title", title), new Pair("description", description != null ? description : ""));
        } else {
            map = null;
        }
        MethodChannel methodChannel = eVar.f3559c;
        if (methodChannel != null) {
            methodChannel.a("onNotificationReceived", map, null);
            return null;
        }
        Intrinsics.k("channel");
        throw null;
    }

    public /* synthetic */ d(J2.a aVar, Object obj, int i10) {
        this.f2727a = i10;
        this.f2728b = obj;
    }

    public /* synthetic */ d(J2.a aVar, Object obj, long j10) {
        this.f2727a = 18;
        this.f2728b = obj;
    }
}
