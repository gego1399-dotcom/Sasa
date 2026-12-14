package y2;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: y2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5289b {

    /* renamed from: a, reason: collision with root package name */
    public final IntentFilter f58185a;

    /* renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f58186b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f58187c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58188d;

    public C5289b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f58185a = intentFilter;
        this.f58186b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Receiver{");
        sb2.append(this.f58186b);
        sb2.append(" filter=");
        sb2.append(this.f58185a);
        if (this.f58188d) {
            sb2.append(" DEAD");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
