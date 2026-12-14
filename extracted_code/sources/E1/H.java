package E1;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class H extends N {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3631a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3632b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public a0 f3633c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f3634d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f3635e;

    public H() {
    }

    @Override // E1.N
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f3633c.f3669a);
        bundle.putBundle("android.messagingStyleUser", this.f3633c.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f3634d);
        if (this.f3634d != null && this.f3635e.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f3634d);
        }
        ArrayList arrayList = this.f3631a;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", G.a(arrayList));
        }
        ArrayList arrayList2 = this.f3632b;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", G.a(arrayList2));
        }
        Boolean bool = this.f3635e;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // E1.N
    public final void apply(InterfaceC0271k interfaceC0271k) {
        Notification.MessagingStyle b7;
        C0280u c0280u = this.mBuilder;
        boolean z5 = false;
        if (c0280u == null || c0280u.f3733a.getApplicationInfo().targetSdkVersion >= 28 || this.f3635e != null) {
            Boolean bool = this.f3635e;
            if (bool != null) {
                z5 = bool.booleanValue();
            }
        } else if (this.f3634d != null) {
            z5 = true;
        }
        this.f3635e = Boolean.valueOf(z5);
        if (Build.VERSION.SDK_INT >= 28) {
            a0 a0Var = this.f3633c;
            a0Var.getClass();
            b7 = D.a(AbstractC0274n.h(a0Var));
        } else {
            b7 = B.b(this.f3633c.f3669a);
        }
        Iterator it = this.f3631a.iterator();
        while (it.hasNext()) {
            B.a(b7, ((G) it.next()).c());
        }
        Iterator it2 = this.f3632b.iterator();
        while (it2.hasNext()) {
            C.a(b7, ((G) it2.next()).c());
        }
        if (this.f3635e.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            B.c(b7, this.f3634d);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            D.b(b7, this.f3635e.booleanValue());
        }
        b7.setBuilder(((Q) interfaceC0271k).f3651b);
    }

    @Override // E1.N
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // E1.N
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList arrayList = this.f3631a;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f3633c = a0.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            a0 a0Var = new a0();
            a0Var.f3669a = string;
            a0Var.f3670b = null;
            a0Var.f3671c = null;
            a0Var.f3672d = null;
            a0Var.f3673e = false;
            a0Var.f3674f = false;
            this.f3633c = a0Var;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f3634d = charSequence;
        if (charSequence == null) {
            this.f3634d = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(G.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f3632b.addAll(G.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f3635e = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public H(a0 a0Var) {
        if (!TextUtils.isEmpty(a0Var.f3669a)) {
            this.f3633c = a0Var;
            return;
        }
        throw new IllegalArgumentException("User's name must not be empty.");
    }
}
