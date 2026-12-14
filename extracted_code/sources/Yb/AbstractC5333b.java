package yb;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.I;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.auth.B;
import com.google.android.gms.internal.auth.C2046a;
import com.google.android.gms.internal.auth.C2065j0;
import com.google.android.gms.internal.auth.M0;
import com.google.android.gms.internal.auth.Q0;
import com.google.android.gms.internal.auth.R0;
import com.google.android.gms.internal.auth.S0;
import com.google.android.gms.internal.auth.Z;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.tasks.Task;
import de.C2959j;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: yb.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5333b {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f58477a = {AccountType.GOOGLE, "com.google.work", "cn.google"};

    /* renamed from: b, reason: collision with root package name */
    public static final ComponentName f58478b = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f58479c = new Logger("Auth", "GoogleAuthUtil");

    public static void a(Context context, String str) {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        f(context);
        Bundle bundle = new Bundle();
        g(context, bundle);
        B.c(context);
        ((S0) ((R0) Q0.f29380b.f29381a.b())).getClass();
        if (((Boolean) S0.f29384b.b()).booleanValue() && i(context)) {
            C2046a c2046a = new C2046a(context, C2046a.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
            zzbw zzbwVar = new zzbw();
            zzbwVar.f29483b = str;
            try {
                e(c2046a.doWrite(TaskApiCall.builder().setFeatures(AbstractC5335d.f58482c).run(new C2065j0(c2046a, zzbwVar, 4)).setMethodKey(1513).build()), "clear token");
                return;
            } catch (Fb.c e10) {
                f58479c.w("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e10));
            }
        }
        d(context, f58478b, new C5336e(str, bundle));
    }

    public static String b(Context context, Account account, String str) {
        Account account2;
        String str2;
        TokenData tokenData;
        Bundle bundle;
        Logger logger = f58479c;
        Bundle bundle2 = new Bundle();
        h(account);
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        Preconditions.checkNotEmpty(str, "Scope cannot be empty or null.");
        h(account);
        f(context);
        Bundle bundle3 = new Bundle(bundle2);
        g(context, bundle3);
        B.c(context);
        ((S0) ((R0) Q0.f29380b.f29381a.b())).getClass();
        if (((Boolean) S0.f29384b.b()).booleanValue() && i(context)) {
            C2046a c2046a = new C2046a(context, C2046a.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
            Preconditions.checkNotNull(account, "Account name cannot be null!");
            Preconditions.checkNotEmpty(str, "Scope cannot be null!");
            TaskApiCall.Builder features = TaskApiCall.builder().setFeatures(AbstractC5335d.f58482c);
            i iVar = new i(c2046a, account, str, bundle3, 23);
            account2 = account;
            str2 = str;
            bundle3 = bundle3;
            try {
                bundle = (Bundle) e(c2046a.doWrite(features.run(iVar).setMethodKey(1512).build()), "token retrieval");
            } catch (Fb.c e10) {
                logger.w("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "token retrieval", Log.getStackTraceString(e10));
            }
            if (bundle != null) {
                tokenData = c(context, bundle);
                return tokenData.f28576b;
            }
            logger.w("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        account2 = account;
        str2 = str;
        tokenData = (TokenData) d(context, f58478b, new C2959j((Object) account2, (Object) str2, (Object) bundle3, (Object) context, 22, false));
        return tokenData.f28576b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0272, code lost:
    
        if (g0.AbstractC3328c.c(33, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x027a, code lost:
    
        if (g0.AbstractC3328c.c(34, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0282, code lost:
    
        if (g0.AbstractC3328c.c(35, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x028a, code lost:
    
        if (g0.AbstractC3328c.c(36, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0292, code lost:
    
        if (g0.AbstractC3328c.c(37, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x029a, code lost:
    
        if (g0.AbstractC3328c.c(39, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a2, code lost:
    
        if (g0.AbstractC3328c.c(31, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02aa, code lost:
    
        if (g0.AbstractC3328c.c(38, r14) == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02b2, code lost:
    
        if (g0.AbstractC3328c.c(5, r14) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b9, code lost:
    
        if (g0.AbstractC3328c.c(6, r14) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02c0, code lost:
    
        if (g0.AbstractC3328c.c(7, r14) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02c8, code lost:
    
        if (g0.AbstractC3328c.c(58, r14) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02d0, code lost:
    
        if (g0.AbstractC3328c.c(60, r14) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02d8, code lost:
    
        throw new yb.C5332a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02de, code lost:
    
        throw new java.io.IOException(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02df, code lost:
    
        com.google.android.gms.internal.auth.B.c(r16);
        ((com.google.android.gms.internal.auth.P0) com.google.android.gms.internal.auth.N0.f29372b.a()).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02f9, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.internal.auth.P0.f29378a.b()).booleanValue() == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02fb, code lost:
    
        if (r0 == null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02fd, code lost:
    
        if (r2 != null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0300, code lost:
    
        r3 = com.google.android.gms.auth.UserRecoverableAuthException.f28582c;
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r2);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x030f, code lost:
    
        throw new com.google.android.gms.auth.UserRecoverableAuthException(r1, r2, yb.EnumC5338g.f58486b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x031d, code lost:
    
        if (com.google.android.gms.common.GoogleApiAvailability.getInstance().getApkVersion(r16) < Integer.MAX_VALUE) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x031f, code lost:
    
        if (r0 != null) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0321, code lost:
    
        r5.e("Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates a bug in Gms implementation.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0328, code lost:
    
        if (r2 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x032a, code lost:
    
        r5.e(A.B.m("no recovery Intent found with status=", r1, " for method=getTokenWithDetails. This shouldn't happen"), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x033c, code lost:
    
        throw new com.google.android.gms.auth.UserRecoverableAuthException(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0342, code lost:
    
        throw new com.google.android.gms.auth.UserRecoverableAuthException(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x013b, code lost:
    
        r3 = new java.lang.StringBuilder("[GoogleAuthUtil] error status:");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0142, code lost:
    
        switch(r14) {
            case 1: goto L147;
            case 2: goto L146;
            case 3: goto L145;
            case 4: goto L144;
            case 5: goto L143;
            case 6: goto L142;
            case 7: goto L141;
            case 8: goto L140;
            case 9: goto L139;
            case 10: goto L138;
            case 11: goto L137;
            case 12: goto L136;
            case 13: goto L135;
            case 14: goto L134;
            case 15: goto L133;
            case 16: goto L132;
            case 17: goto L131;
            case 18: goto L130;
            case 19: goto L129;
            case 20: goto L128;
            case 21: goto L127;
            case 22: goto L126;
            case 23: goto L125;
            case 24: goto L124;
            case 25: goto L123;
            case 26: goto L122;
            case 27: goto L121;
            case 28: goto L120;
            case 29: goto L119;
            case 30: goto L118;
            case 31: goto L117;
            case 32: goto L116;
            case 33: goto L115;
            case 34: goto L114;
            case 35: goto L113;
            case 36: goto L112;
            case 37: goto L111;
            case 38: goto L110;
            case 39: goto L109;
            case 40: goto L108;
            case 41: goto L107;
            case 42: goto L106;
            case 43: goto L148;
            case 44: goto L105;
            case 45: goto L104;
            case 46: goto L103;
            case 47: goto L102;
            case 48: goto L101;
            case 49: goto L100;
            case 50: goto L99;
            case 51: goto L98;
            case 52: goto L97;
            case 53: goto L96;
            case 54: goto L95;
            case 55: goto L94;
            case 56: goto L93;
            case 57: goto L92;
            case 58: goto L91;
            case 59: goto L90;
            case 60: goto L89;
            case 61: goto L88;
            default: goto L87;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0145, code lost:
    
        r8 = "null";
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0149, code lost:
    
        r8 = "APP_SUSPENDED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x014d, code lost:
    
        r8 = "ACCOUNT_NOT_PRESENT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0151, code lost:
    
        r8 = "AUTH_BINDING_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0155, code lost:
    
        r8 = "AUTH_SECURITY_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0159, code lost:
    
        r8 = "GPLUS_PROFILE_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x015d, code lost:
    
        r8 = "GPLUS_INTERSTITIAL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0161, code lost:
    
        r8 = "GPLUS_INVALID_CHAR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0165, code lost:
    
        r8 = "GPLUS_NICKNAME";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0169, code lost:
    
        r8 = "GPLUS_OTHER";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x016d, code lost:
    
        r8 = "USERNAME_UNAVAILABLE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0171, code lost:
    
        r8 = "SERVER_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0175, code lost:
    
        r8 = "REQUEST_DENIED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0179, code lost:
    
        r8 = "NO_GMAIL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x017d, code lost:
    
        r8 = "NOT_LOGGED_IN";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0181, code lost:
    
        r8 = "LOGIN_FAIL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0185, code lost:
    
        r8 = "EXISTING_USERNAME";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0189, code lost:
    
        r8 = "DELETED_GMAIL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x018d, code lost:
    
        r8 = "BAD_USERNAME";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0191, code lost:
    
        r8 = "BAD_PASSWORD";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0195, code lost:
    
        r8 = "ALREADY_HAS_GMAIL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0198, code lost:
    
        r8 = "DEVICE_MANAGEMENT_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x019c, code lost:
    
        r8 = "DM_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a0, code lost:
    
        r8 = "DM_SCREENLOCK_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a4, code lost:
    
        r8 = "DM_DEACTIVATED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a8, code lost:
    
        r8 = "DM_STALE_SYNC_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ac, code lost:
    
        r8 = "DM_ADMIN_PENDING_APPROVAL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b0, code lost:
    
        r8 = "DM_ADMIN_BLOCKED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01b4, code lost:
    
        r8 = "DM_SYNC_DISABLED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01b8, code lost:
    
        r8 = "DM_INTERNAL_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01bc, code lost:
    
        r8 = "THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c0, code lost:
    
        r8 = "UNREGISTERED_ON_API_CONSOLE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c3, code lost:
    
        r8 = "INVALID_AUDIENCE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c6, code lost:
    
        r8 = "RESTRICTED_CLIENT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01c9, code lost:
    
        r8 = "PERMISSION_DENIED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01cd, code lost:
    
        r8 = "USER_CANCEL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d0, code lost:
    
        r8 = "INVALID_SCOPE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01d2, code lost:
    
        r8 = "NEED_REMOTE_CONSENT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01d5, code lost:
    
        r8 = "NEED_PERMISSION";
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d8, code lost:
    
        r8 = "CHALLENGE_REQUIRED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01db, code lost:
    
        r8 = "SERVICE_DISABLED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01de, code lost:
    
        r8 = "ACCOUNT_DELETED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01e1, code lost:
    
        r8 = "CAPTCHA";
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e4, code lost:
    
        r8 = "ACCOUNT_DISABLED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e7, code lost:
    
        r8 = "TERMS_NOT_AGREED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ea, code lost:
    
        r8 = "NOT_VERIFIED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ed, code lost:
    
        r8 = com.huawei.hms.framework.network.grs.GrsBaseInfo.CountryCodeSource.UNKNOWN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f0, code lost:
    
        r8 = "NEEDS_BROWSER";
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f3, code lost:
    
        r8 = "NEEDS_POST_SIGN_IN_FLOW";
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f6, code lost:
    
        r8 = "NEEDS_2F";
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f9, code lost:
    
        r8 = "EMPTY_CONSUMER_PKG_OR_SIG";
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fc, code lost:
    
        r8 = "BAD_TOKEN_REQUEST";
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ff, code lost:
    
        r8 = "BAD_AUTHENTICATION";
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0202, code lost:
    
        r8 = "ILLEGAL_ARGUMENT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0205, code lost:
    
        r8 = "INTNERNAL_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0208, code lost:
    
        r8 = "SERVICE_UNAVAILABLE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x020b, code lost:
    
        r8 = "NETWORK_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x020e, code lost:
    
        r8 = "UNKNOWN_ERROR";
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0211, code lost:
    
        r8 = "SUCCESS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0214, code lost:
    
        r8 = "SOCKET_TIMEOUT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0217, code lost:
    
        r8 = "CLIENT_LOGIN_DISABLED";
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0219, code lost:
    
        r3.append(r8);
        r3.append(" with method:getTokenWithDetails");
        r5 = yb.AbstractC5333b.f58479c;
        r5.w(r3.toString(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0232, code lost:
    
        if (g0.AbstractC3328c.c(9, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x023a, code lost:
    
        if (g0.AbstractC3328c.c(19, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0242, code lost:
    
        if (g0.AbstractC3328c.c(23, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x024a, code lost:
    
        if (g0.AbstractC3328c.c(24, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0252, code lost:
    
        if (g0.AbstractC3328c.c(14, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025a, code lost:
    
        if (g0.AbstractC3328c.c(26, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0262, code lost:
    
        if (g0.AbstractC3328c.c(40, r14) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x026a, code lost:
    
        if (g0.AbstractC3328c.c(32, r14) != false) goto L196;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.auth.TokenData c(android.content.Context r16, android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yb.AbstractC5333b.c(android.content.Context, android.os.Bundle):com.google.android.gms.auth.TokenData");
    }

    public static Object d(Context context, ComponentName componentName, InterfaceC5337f interfaceC5337f) {
        BlockingServiceConnection blockingServiceConnection = new BlockingServiceConnection();
        GmsClientSupervisor gmsClientSupervisor = GmsClientSupervisor.getInstance(context);
        try {
            try {
                if (!gmsClientSupervisor.bindService(componentName, blockingServiceConnection, "GoogleAuthUtil", null)) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    return interfaceC5337f.a(blockingServiceConnection.getService());
                } catch (RemoteException | InterruptedException | TimeoutException e10) {
                    throw new IOException("Error on service connection.", e10);
                }
            } finally {
                gmsClientSupervisor.unbindService(componentName, blockingServiceConnection, "GoogleAuthUtil");
            }
        } catch (SecurityException e11) {
            Log.w("GoogleAuthUtil", "SecurityException while bind to auth service: " + e11.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e11);
        }
    }

    public static Object e(Task task, String str) {
        Logger logger = f58479c;
        try {
            return I.J(task);
        } catch (InterruptedException e10) {
            String m = A.B.m("Interrupted while waiting for the task of ", str, " to finish.");
            logger.w(m, new Object[0]);
            throw new IOException(m, e10);
        } catch (CancellationException e11) {
            String m6 = A.B.m("Canceled while waiting for the task of ", str, " to finish.");
            logger.w(m6, new Object[0]);
            throw new IOException(m6, e11);
        } catch (ExecutionException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof Fb.c) {
                throw ((Fb.c) cause);
            }
            String m8 = A.B.m("Unable to get a result for ", str, " due to ExecutionException.");
            logger.w(m8, new Object[0]);
            throw new IOException(m8, e12);
        }
    }

    public static void f(Context context) {
        try {
            GooglePlayServicesUtilLight.ensurePlayServicesAvailable(context.getApplicationContext(), 8400000);
        } catch (GooglePlayServicesIncorrectManifestValueException | com.google.android.gms.common.b e10) {
            throw new C5332a(e10.getMessage(), e10);
        } catch (com.google.android.gms.common.c e11) {
            throw new C5334c(e11.getMessage(), new Intent(e11.f28968a));
        }
    }

    public static void g(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        if (TextUtils.isEmpty(bundle.getString("androidPackageName"))) {
            bundle.putString("androidPackageName", str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    public static void h(Account account) {
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        for (int i10 = 0; i10 < 3; i10++) {
            if (f58477a[i10].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    public static boolean i(Context context) {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context, 17895000) != 0) {
            return false;
        }
        ((S0) ((R0) Q0.f29380b.f29381a.b())).getClass();
        Z k10 = ((M0) S0.f29383a.b()).k();
        String str = context.getApplicationInfo().packageName;
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
