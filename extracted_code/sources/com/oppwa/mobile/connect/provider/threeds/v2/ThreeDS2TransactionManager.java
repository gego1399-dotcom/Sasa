package com.oppwa.mobile.connect.provider.threeds.v2;

import android.app.Activity;
import android.content.Context;
import com.nsoftware.ipworks3ds.sdk.ChallengeParameters;
import com.nsoftware.ipworks3ds.sdk.ConfigParameters;
import com.nsoftware.ipworks3ds.sdk.SecurityEventListener;
import com.nsoftware.ipworks3ds.sdk.ThreeDS2Service;
import com.nsoftware.ipworks3ds.sdk.Transaction;
import com.nsoftware.ipworks3ds.sdk.Warning;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.Logger;
import com.oppwa.mobile.connect.utils.StringUtils;
import java.util.List;
import java.util.Optional;

/* loaded from: classes4.dex */
public class ThreeDS2TransactionManager {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39891a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreeDS2Service f39892b;

    /* renamed from: c, reason: collision with root package name */
    private final ThreeDSConfig f39893c;

    /* renamed from: d, reason: collision with root package name */
    private final e f39894d = new e();

    /* renamed from: e, reason: collision with root package name */
    private Transaction f39895e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f39896f;

    public ThreeDS2TransactionManager(Context context, ThreeDS2Service threeDS2Service, ThreeDSConfig threeDSConfig) {
        this.f39891a = context;
        this.f39892b = threeDS2Service;
        this.f39893c = threeDSConfig;
        cleanUp();
    }

    private ChallengeParameters a(String str) {
        ChallengeParameters challengeParameters = new ChallengeParameters();
        challengeParameters.setThreeDSServerAuthResponse(str);
        if (this.f39893c.isThreeDSRequestorAppUrlUsed()) {
            challengeParameters.setThreeDSRequestorAppURL(a());
        }
        return challengeParameters;
    }

    private String b() {
        return (String) Optional.ofNullable(h().getAuthenticationRequestParameters()).map(new h()).orElse(null);
    }

    private String c(String str) throws PaymentException {
        try {
            return HttpUtils.sendPostRequest(str);
        } catch (Exception e10) {
            throw new PaymentException(a("Fail to load challenge completion callback url", e10));
        }
    }

    public void cleanUp() {
        Logger.info("ThreeDS2", "Cleaning up ThreeDS2Service.");
        g();
        this.f39894d.a();
        try {
            Optional.ofNullable(this.f39895e).ifPresent(new g());
            this.f39895e = null;
            this.f39892b.cleanup(this.f39891a);
            this.f39896f = false;
            Logger.info("ThreeDS2", "ThreeDS2Service cleaned up.");
        } catch (Exception unused) {
        }
    }

    public void doChallenge(Activity activity, String str, String str2) throws PaymentException {
        PaymentError a2;
        Logger.info("ThreeDS2", "Starting challenge.");
        try {
            b bVar = new b();
            h().doChallenge(activity, a(str), bVar, this.f39893c.getSdkMaxTimeout());
            bVar.a();
            a2 = bVar.b();
            if (str2 != null) {
                a(activity, str2);
            }
        } catch (Exception e10) {
            a2 = a("Challenge failed", e10);
        }
        if (a2 != null) {
            if (a2.getErrorCode() != ErrorCode.ERROR_CODE_THREEDS2_CANCELED) {
                f();
            }
            throw new PaymentException(a2);
        }
    }

    public void f() {
        a(this.f39894d.b());
    }

    public void g() {
        a(this.f39894d.c());
    }

    public List<Warning> getWarnings() throws PaymentException {
        Logger.info("ThreeDS2", "Getting warnings.");
        if (!this.f39896f) {
            a(new ConfigParameters.DirectoryServerInfo("", "", ""));
        }
        try {
            return this.f39892b.getWarnings();
        } catch (Exception e10) {
            throw new PaymentException(a("Fail to get warnings", e10));
        }
    }

    public Transaction h() {
        return (Transaction) Optional.ofNullable(this.f39895e).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(28));
    }

    public void initialize(ThreeDS2Info threeDS2Info) throws PaymentException {
        String requireProtocolVersion = threeDS2Info.requireProtocolVersion();
        b(new ConfigParameters.DirectoryServerInfo(threeDS2Info.requireDsRefId(), threeDS2Info.requireDsCert(), threeDS2Info.requireDsRootCa()));
        Logger.info("ThreeDS2", "Creating transaction for brand '" + threeDS2Info.getBrand() + "', protocol version '" + requireProtocolVersion + "', directory server id '" + threeDS2Info.requireDsRefId() + "'.");
        try {
            this.f39895e = this.f39892b.createTransaction(threeDS2Info.requireDsRefId(), requireProtocolVersion);
        } catch (Exception e10) {
            throw new PaymentException(a("Fail to create transaction", e10));
        }
    }

    public String requireAuthRequest() throws PaymentException {
        Logger.info("ThreeDS2", "Getting auth request.");
        try {
            return (String) Optional.ofNullable((String) Optional.ofNullable(h().getAuthenticationRequestParameters()).map(new f()).orElse(null)).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(27));
        } catch (Exception e10) {
            throw new PaymentException(a("Fail to get auth request", e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException d() {
        return new PaymentException(PaymentError.getThreeDS2Error("Auth request can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException e() {
        return new IllegalStateException("Transaction is null, make sure you called initializeTransaction(ThreeDS2Info threeDS2Info) first");
    }

    public String c() {
        try {
            String sDKVersion = this.f39892b.getSDKVersion();
            if (sDKVersion != null) {
                return StringUtils.unmaskNumbers(sDKVersion);
            }
            return null;
        } catch (Exception e10) {
            Logger.error("ThreeDS2", "Fail to get SDK version", e10);
            return null;
        }
    }

    private void b(ConfigParameters.DirectoryServerInfo directoryServerInfo) throws PaymentException {
        cleanUp();
        a(directoryServerInfo);
    }

    private void a(Activity activity, String str) throws PaymentException {
        Logger.info("ThreeDS2", "Sending challenge completion callback.");
        String c2 = c(str);
        a aVar = new a();
        a(activity, c2, aVar);
        try {
            aVar.a();
            PaymentError b7 = aVar.b();
            if (b7 != null) {
                throw new PaymentException(b7);
            }
        } catch (InterruptedException e10) {
            throw new PaymentException(a("Interrupted while await", e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Activity activity, a aVar, String str) {
        new c(activity.getApplicationContext(), aVar).a(str);
    }

    public void a(final Activity activity, final String str, final a aVar) {
        activity.runOnUiThread(new Runnable() { // from class: com.oppwa.mobile.connect.provider.threeds.v2.i
            @Override // java.lang.Runnable
            public final void run() {
                ThreeDS2TransactionManager.a(activity, aVar, str);
            }
        });
    }

    private String a() {
        String str = "ipworks3ds://" + this.f39891a.getPackageName() + ".oob";
        String b7 = b();
        if (b7 != null) {
            str = j0.f.i(str, "?transID=", b7);
        }
        Logger.info("ThreeDS2", "Requestor app URL: '" + str + "'.");
        return str;
    }

    private void a(ConfigParameters.DirectoryServerInfo directoryServerInfo) throws PaymentException {
        Logger.info("ThreeDS2", "Initializing ThreeDS2Service.\n" + this.f39893c);
        try {
            this.f39892b.initialize(this.f39891a, d.a(this.f39893c, directoryServerInfo), this.f39893c.getLocale(), this.f39893c.getUiCustomization(), this.f39894d, (SecurityEventListener) null);
            this.f39896f = true;
            Logger.info("ThreeDS2", "Initialized with " + c());
        } catch (Exception e10) {
            throw new PaymentException(a("ThreeDS2Service initialization failed", e10));
        }
    }

    private void a(List<String> list) {
        list.forEach(new com.oppwa.mobile.connect.provider.g(2));
    }

    private PaymentError a(String str, Throwable th2) {
        Logger.error("ThreeDS2", str, th2);
        return PaymentError.getThreeDS2Error(str);
    }
}
