package lg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4158b extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final Context f51440a;

    /* renamed from: b, reason: collision with root package name */
    public final IntentFilter f51441b;

    /* renamed from: c, reason: collision with root package name */
    public final AudioManager f51442c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f51443d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f51444e;

    /* renamed from: f, reason: collision with root package name */
    public C4157a f51445f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f51446g;

    public C4158b(Context context) {
        Intrinsics.d(context, "context");
        this.f51440a = context;
        IntentFilter intentFilter = new IntentFilter();
        this.f51441b = intentFilter;
        Object systemService = context.getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f51442c = (AudioManager) systemService;
        this.f51443d = new HashSet();
        this.f51444e = new HashSet();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.d(context, "context");
        Intrinsics.d(intent, "intent");
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        HashSet hashSet = this.f51443d;
        if (intExtra == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC4159c) it.next()).getClass();
            }
        } else {
            if (intExtra != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((InterfaceC4159c) it2.next()).getClass();
            }
        }
    }
}
