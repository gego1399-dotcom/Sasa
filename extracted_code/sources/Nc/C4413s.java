package nc;

import Na.C0617m;
import Na.C0626w;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2137c2;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2227l2;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2256o1;
import com.google.android.gms.internal.measurement.C2316u2;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: nc.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4413s implements InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52804b = new C4413s(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52805c = new C4413s(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52806d = new C4413s(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52807e = new C4413s(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52808f = new C4413s(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52809g = new C4413s(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52810h = new C4413s(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52811i = new C4413s(7);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C4413s f52812j = new C4413s(8);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52813a;

    public /* synthetic */ C4413s(int i10) {
        this.f52813a = i10;
    }

    public static final String a(String str) {
        HashSet hashSet = za.e.f59088f;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset forName = Charset.forName(Constants.ENCODING);
            Intrinsics.c(forName, "Charset.forName(charsetName)");
            byte[] bytes = str.getBytes(forName);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] digest = messageDigest.digest();
            Intrinsics.c(digest, "digest.digest()");
            return Ha.k.a(digest);
        } catch (UnsupportedEncodingException unused) {
            HashSet hashSet2 = ya.o.f58431a;
            return "1";
        } catch (NoSuchAlgorithmException unused2) {
            HashSet hashSet3 = ya.o.f58431a;
            return "0";
        }
    }

    public static final void c(String str) {
        boolean contains;
        HashSet hashSet = za.e.f59088f;
        if (str == null || str.length() == 0 || str.length() > 40) {
            if (str == null) {
                str = "<None Provided>";
            }
            throw new ya.i(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
        }
        HashSet hashSet2 = za.e.f59088f;
        synchronized (hashSet2) {
            contains = hashSet2.contains(str);
            Unit unit = Unit.INSTANCE;
        }
        if (contains) {
            return;
        }
        if (!new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").c(str)) {
            throw new ya.i(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
        }
        synchronized (hashSet2) {
            hashSet2.add(str);
        }
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f52813a) {
            case 0:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(13, "measurement.rb.attribution.event_params", "value|currency").get();
            case 1:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(55, 90L, "measurement.rb.attribution.client.min_time_after_boot_seconds").get()).longValue());
            case 2:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(30, 3000L, "measurement.rb.attribution.notify_app_delay_millis").get()).longValue());
            case 3:
                List list4 = AbstractC4427z.f52944a;
                return (Boolean) com.google.android.gms.internal.measurement.J1.f29751a.get();
            case 4:
                List list5 = AbstractC4427z.f52944a;
                return Integer.valueOf((int) C2256o1.a());
            case 5:
                List list6 = AbstractC4427z.f52944a;
                return (Boolean) C2316u2.f30444a.get();
            case 6:
                List list7 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(4, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get();
            case 7:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(71, 100000L, "measurement.upload.max_events_per_day").get()).longValue());
            default:
                return new Boolean(((Boolean) C2227l2.f30302a.get()).booleanValue());
        }
    }

    public synchronized C0617m d() {
        Na.z zVar = Na.z.f10739a;
        C0626w b7 = Na.z.b(ya.o.b());
        if (b7 == null) {
            return C0617m.f10670d.e();
        }
        return b7.f10724e;
    }
}
