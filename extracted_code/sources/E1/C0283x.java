package E1;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.talabat.R;

/* renamed from: E1.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0283x extends N {

    /* renamed from: a, reason: collision with root package name */
    public int f3756a;

    /* renamed from: b, reason: collision with root package name */
    public a0 f3757b;

    /* renamed from: c, reason: collision with root package name */
    public PendingIntent f3758c;

    /* renamed from: d, reason: collision with root package name */
    public PendingIntent f3759d;

    /* renamed from: e, reason: collision with root package name */
    public PendingIntent f3760e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3761f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f3762g;

    /* renamed from: h, reason: collision with root package name */
    public Integer f3763h;

    /* renamed from: i, reason: collision with root package name */
    public IconCompat f3764i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f3765j;

    public final C0277q a(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.mBuilder.f3733a.getColor(i12));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.mBuilder.f3733a.getResources().getString(i11));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.mBuilder.f3733a;
        PorterDuff.Mode mode = IconCompat.f21158k;
        context.getClass();
        C0277q a2 = new C0276p(IconCompat.c(context.getResources(), context.getPackageName(), i10), spannableStringBuilder, pendingIntent, new Bundle()).a();
        a2.f3718a.putBoolean("key_action_priority", true);
        return a2;
    }

    @Override // E1.N
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putInt("android.callType", this.f3756a);
        bundle.putBoolean("android.callIsVideo", this.f3761f);
        a0 a0Var = this.f3757b;
        if (a0Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                a0Var.getClass();
                bundle.putParcelable("android.callPerson", AbstractC0281v.b(AbstractC0274n.h(a0Var)));
            } else {
                bundle.putParcelable("android.callPersonCompat", a0Var.b());
            }
        }
        IconCompat iconCompat = this.f3764i;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", iconCompat.f(this.mBuilder.f3733a));
        }
        bundle.putCharSequence("android.verificationText", this.f3765j);
        bundle.putParcelable("android.answerIntent", this.f3758c);
        bundle.putParcelable("android.declineIntent", this.f3759d);
        bundle.putParcelable("android.hangUpIntent", this.f3760e);
        Integer num = this.f3762g;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f3763h;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // E1.N
    public final void apply(InterfaceC0271k interfaceC0271k) {
        int i10 = Build.VERSION.SDK_INT;
        String str = null;
        r5 = null;
        Notification.CallStyle a2 = null;
        if (i10 < 31) {
            Notification.Builder builder = ((Q) interfaceC0271k).f3651b;
            a0 a0Var = this.f3757b;
            builder.setContentTitle(a0Var != null ? a0Var.f3669a : null);
            Bundle bundle = this.mBuilder.f3746p;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.mBuilder.f3746p.getCharSequence("android.text");
            if (charSequence == null) {
                int i11 = this.f3756a;
                if (i11 == 1) {
                    str = this.mBuilder.f3733a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i11 == 2) {
                    str = this.mBuilder.f3733a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i11 == 3) {
                    str = this.mBuilder.f3733a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = str;
            }
            builder.setContentText(charSequence);
            a0 a0Var2 = this.f3757b;
            if (a0Var2 != null) {
                IconCompat iconCompat = a0Var2.f3670b;
                if (iconCompat != null) {
                    builder.setLargeIcon(iconCompat.f(this.mBuilder.f3733a));
                }
                if (i10 >= 28) {
                    a0 a0Var3 = this.f3757b;
                    a0Var3.getClass();
                    AbstractC0281v.a(builder, AbstractC0274n.h(a0Var3));
                } else {
                    builder.addPerson(this.f3757b.f3671c);
                }
            }
            builder.setCategory("call");
            return;
        }
        int i12 = this.f3756a;
        if (i12 == 1) {
            a0 a0Var4 = this.f3757b;
            a0Var4.getClass();
            a2 = AbstractC0282w.a(AbstractC0274n.h(a0Var4), this.f3759d, this.f3758c);
        } else if (i12 == 2) {
            a0 a0Var5 = this.f3757b;
            a0Var5.getClass();
            a2 = AbstractC0282w.b(AbstractC0274n.h(a0Var5), this.f3760e);
        } else if (i12 == 3) {
            a0 a0Var6 = this.f3757b;
            a0Var6.getClass();
            a2 = AbstractC0282w.c(AbstractC0274n.h(a0Var6), this.f3760e, this.f3758c);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            String.valueOf(this.f3756a);
        }
        if (a2 != null) {
            a2.setBuilder(((Q) interfaceC0271k).f3651b);
            Integer num = this.f3762g;
            if (num != null) {
                AbstractC0282w.d(a2, num.intValue());
            }
            Integer num2 = this.f3763h;
            if (num2 != null) {
                AbstractC0282w.e(a2, num2.intValue());
            }
            AbstractC0282w.h(a2, this.f3765j);
            IconCompat iconCompat2 = this.f3764i;
            if (iconCompat2 != null) {
                AbstractC0282w.g(a2, iconCompat2.f(this.mBuilder.f3733a));
            }
            AbstractC0282w.f(a2, this.f3761f);
        }
    }

    @Override // E1.N
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // E1.N
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.f3756a = bundle.getInt("android.callType");
        this.f3761f = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f3757b = AbstractC0274n.b((Person) bundle.getParcelable("android.callPerson"));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f3757b = a0.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f3764i = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f3764i = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f3765j = bundle.getCharSequence("android.verificationText");
        this.f3758c = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f3759d = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f3760e = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f3762g = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.f3763h = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }
}
