package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Build;
import com.fingerprintjs.android.fpjs_pro.C1703a;
import com.fingerprintjs.android.fpjs_pro.C1705c;
import com.fingerprintjs.android.fpjs_pro.C1706d;
import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import com.fingerprintjs.android.fpjs_pro.InvalidProxyIntegrationHeaders;
import com.fingerprintjs.android.fpjs_pro.NotAvailableWithoutUA;
import com.fingerprintjs.android.fpjs_pro.UnknownError;
import com.fingerprintjs.android.fpjs_pro_internal.getRightG17489;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0004\n\u0002\u0018\u0002\b\u0001\u0018\u0000"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/I2;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class I2 extends bx {

    /* renamed from: h, reason: collision with root package name */
    public static int f27193h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f27194i = 1;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f27195d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1988p1 f27196e;

    /* renamed from: f, reason: collision with root package name */
    public final FingerprintJSProResponse f27197f;

    /* renamed from: g, reason: collision with root package name */
    public final Error f27198g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I2(byte[] bArr, boolean z5, InterfaceC1988p1 interfaceC1988p1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        super(bArr);
        String str;
        interfaceC1988p1 = (i10 & 4) != 0 ? new s3() : interfaceC1988p1;
        this.f27195d = z5;
        this.f27196e = interfaceC1988p1;
        try {
            JSONObject jSONObject = new JSONObject(bArr != null ? new String(bArr, kotlin.text.a.f50919a) : "{}");
            str = jSONObject.optString(AbstractC1978n.b(yY18494.component9(), yY18494.component9(), -1118098740, yY18494.component9(), 1118098745, yY18494.component9()));
            try {
                if (jSONObject.has(AbstractC1978n.a())) {
                    this.f27198g = d(str, jSONObject);
                } else {
                    this.f27197f = (FingerprintJSProResponse) b(new Object[]{this, str, jSONObject}, getRightG17489.e.component9(), getRightG17489.e.component9(), -1825069459, 1825069459, getRightG17489.e.component9(), getRightG17489.e.component9());
                }
            } catch (Exception unused) {
                this.f27197f = null;
                this.f27198g = new com.fingerprintjs.android.fpjs_pro.y(str, "Response cannot be parsed");
            }
        } catch (Exception unused2) {
            str = "";
        }
    }

    public static Object b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        com.fingerprintjs.android.fpjs_pro.A a2;
        String str;
        String str2;
        String str3;
        com.fingerprintjs.android.fpjs_pro.q qVar;
        int i16 = ~i13;
        int i17 = ~(i16 | i12);
        int i18 = (~(i16 | i15)) | i17;
        int i19 = ~i12;
        int i20 = ~(i19 | i13);
        int i21 = i17 | i20 | (~(i19 | i15));
        int i22 = (~((~i15) | i19)) | i17 | i20;
        int i23 = ((-410517504) * i11) + (217841664 * i10) + ((-88866816) * i14) + (865627525 * i22) + ((-1731255050) * i21) + ((-1698084721) * i18) + (776760710 * i12) + ((-1820121865) * i13) + 1478230016;
        int j10 = Re.j.j(i11, 1794320298, ((-369695973) * i10) + i13 + i12 + i14);
        int i24 = (-1328892763) * i10;
        int i25 = i11 * (-1296121642);
        int k10 = Re.j.k(j10, -1691287552, i25 + i24 + (1872134975 * i14) + (i22 * 699) + (i21 * (-1398)) + (i18 * 2097) + (i12 * 1872135674) + ((i13 * 1872133577) - 2052485254), -1729036288, ((-175177728) * j10) + i23);
        if (k10 == 1) {
            I2 i26 = (I2) objArr[0];
            int i27 = (f27194i + 125) % 128;
            f27193h = i27;
            FingerprintJSProResponse fingerprintJSProResponse = i26.f27197f;
            int i28 = (i27 ^ 77) + ((i27 & 77) << 1);
            f27194i = i28 % 128;
            if (i28 % 2 != 0) {
                return fingerprintJSProResponse;
            }
            throw null;
        }
        if (k10 == 2) {
            JSONObject optJSONObject = ((JSONObject) objArr[0]).optJSONObject("confidence");
            return new com.fingerprintjs.android.fpjs_pro.e(optJSONObject != null ? optJSONObject.optDouble("score", 0.0d) : 0.0d);
        }
        I2 i29 = (I2) objArr[0];
        String str4 = (String) objArr[1];
        JSONObject jSONObject = (JSONObject) objArr[2];
        String j11 = AbstractC1940f1.j("sealedResult", jSONObject);
        JSONObject jSONObject2 = jSONObject.getJSONObject("products").getJSONObject("identification").getJSONObject("data").getJSONObject("result");
        String string = jSONObject2.getString("visitorId");
        Intrinsics.checkNotNull(jSONObject2);
        com.fingerprintjs.android.fpjs_pro.e eVar = (com.fingerprintjs.android.fpjs_pro.e) b(new Object[]{jSONObject2}, getRightG17489.e.component9(), getRightG17489.e.component9(), 2065456166, -2065456164, getRightG17489.e.component9(), getRightG17489.e.component9());
        JSONObject optJSONObject2 = jSONObject2.optJSONObject("firstSeenAt");
        String optString = optJSONObject2 != null ? optJSONObject2.optString("global") : null;
        if (optString == null) {
            optString = "n\\a";
        }
        String optString2 = optJSONObject2 != null ? optJSONObject2.optString("subscription") : null;
        if (optString2 == null) {
            optString2 = "n\\a";
        }
        com.fingerprintjs.android.fpjs_pro.A a10 = new com.fingerprintjs.android.fpjs_pro.A(optString, optString2);
        JSONObject optJSONObject3 = jSONObject2.optJSONObject("lastSeenAt");
        String optString3 = optJSONObject3 != null ? optJSONObject3.optString("global") : null;
        if (optString3 == null) {
            optString3 = "n\\a";
        }
        String optString4 = optJSONObject3 != null ? optJSONObject3.optString("subscription") : null;
        if (optString4 == null) {
            optString4 = "n\\a";
        }
        com.fingerprintjs.android.fpjs_pro.A a11 = new com.fingerprintjs.android.fpjs_pro.A(optString3, optString4);
        boolean optBoolean = jSONObject2.optBoolean("visitorFound", false);
        if (i29.f27195d) {
            String optString5 = jSONObject2.optString("ip", "n\\a");
            JSONObject optJSONObject4 = jSONObject2.optJSONObject("ipLocation");
            int optInt = optJSONObject4 != null ? optJSONObject4.optInt("accuracyRadius", 0) : 0;
            double optDouble = optJSONObject4 != null ? optJSONObject4.optDouble(Param.LATITUDE, 0.0d) : 0.0d;
            double optDouble2 = optJSONObject4 != null ? optJSONObject4.optDouble(Param.LONGITUDE, 0.0d) : 0.0d;
            String optString6 = optJSONObject4 != null ? optJSONObject4.optString("postalCode", "n\\a") : null;
            String str5 = optString6 == null ? "n\\a" : optString6;
            String optString7 = optJSONObject4 != null ? optJSONObject4.optString("timezone", "n\\a") : null;
            String str6 = optString7 == null ? "n\\a" : optString7;
            JSONObject optJSONObject5 = optJSONObject4 != null ? optJSONObject4.optJSONObject("city") : null;
            String optString8 = optJSONObject5 != null ? optJSONObject5.optString("name", "n\\a") : null;
            if (optString8 == null) {
                optString8 = "n\\a";
            }
            com.fingerprintjs.android.fpjs_pro.m mVar = new com.fingerprintjs.android.fpjs_pro.m(optString8);
            JSONObject optJSONObject6 = optJSONObject4 != null ? optJSONObject4.optJSONObject("country") : null;
            String optString9 = optJSONObject6 != null ? optJSONObject6.optString("code", "n\\a") : null;
            String str7 = optString9 == null ? "n\\a" : optString9;
            String optString10 = optJSONObject6 != null ? optJSONObject6.optString("name", "n\\a") : null;
            if (optString10 == null) {
                optString10 = "n\\a";
            }
            com.fingerprintjs.android.fpjs_pro.o oVar = new com.fingerprintjs.android.fpjs_pro.o(str7, optString10);
            JSONObject optJSONObject7 = optJSONObject4 != null ? optJSONObject4.optJSONObject("continent") : null;
            String optString11 = optJSONObject7 != null ? optJSONObject7.optString("code", "n\\a") : null;
            if (optString11 == null) {
                optString11 = "n\\a";
            }
            String optString12 = optJSONObject7 != null ? optJSONObject7.optString("name", "n\\a") : null;
            if (optString12 == null) {
                optString12 = "n\\a";
            }
            com.fingerprintjs.android.fpjs_pro.n nVar = new com.fingerprintjs.android.fpjs_pro.n(optString11, optString12);
            JSONArray optJSONArray = optJSONObject4 != null ? optJSONObject4.optJSONArray("subdivisions") : null;
            if (optJSONArray == null) {
                optJSONArray = new JSONArray(new JSONObject[0]);
            }
            LinkedList linkedList = new LinkedList();
            int length = optJSONArray.length();
            int i30 = 0;
            while (i30 < length) {
                com.fingerprintjs.android.fpjs_pro.n nVar2 = nVar;
                JSONObject optJSONObject8 = optJSONArray.optJSONObject(i30);
                Intrinsics.checkNotNull(optJSONObject8);
                com.fingerprintjs.android.fpjs_pro.m mVar2 = mVar;
                String optString13 = optJSONObject8.optString("isoCode", "n\\a");
                JSONObject optJSONObject9 = optJSONArray.optJSONObject(i30);
                Intrinsics.checkNotNull(optJSONObject9);
                linkedList.add(new com.fingerprintjs.android.fpjs_pro.p(optString13, optJSONObject9.optString("name", "n\\a")));
                i30++;
                length = length;
                mVar = mVar2;
                nVar = nVar2;
            }
            com.fingerprintjs.android.fpjs_pro.q qVar2 = new com.fingerprintjs.android.fpjs_pro.q(optInt, optDouble, optDouble2, str5, str6, mVar, oVar, nVar, linkedList);
            String optString14 = jSONObject2.optString("os", "Android");
            String str8 = Build.VERSION.CODENAME;
            if (str8 == null) {
                str8 = "";
            }
            str3 = jSONObject2.optString("osVersion", str8);
            a2 = a11;
            str2 = optString14;
            qVar = qVar2;
            str = optString5;
        } else {
            a2 = a11;
            str = "n\\a";
            str2 = str;
            str3 = str2;
            qVar = null;
        }
        Intrinsics.checkNotNull(string);
        return new FingerprintJSProResponse(str4, string, eVar, optBoolean, str, qVar, str2, str3, a10, a2, j11, jSONObject2.toString());
    }

    public final Error c() {
        int i10 = f27193h;
        int i11 = i10 + 37;
        f27194i = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 44 / 0;
        }
        f27194i = ((i10 & 45) + (i10 | 45)) % 128;
        return this.f27198g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Error d(String str, JSONObject jSONObject) {
        Error unknownError;
        Error b7;
        f27193h = (f27194i + 45) % 128;
        JSONObject jSONObject2 = jSONObject.getJSONObject(AbstractC1978n.a());
        AbstractC1978n.f28306q = (AbstractC1978n.f28305p + 121) % 128;
        String str2 = AbstractC1978n.n;
        int component9 = yY18494.component9();
        int i10 = ~(((-750860785) & component9) | ((-750860785) ^ component9));
        int i11 = -(-(((138412304 & i10) | (138412304 ^ i10)) * (-814)));
        int i12 = (251181221 ^ i11) + ((i11 & 251181221) << 1);
        int i13 = ~component9;
        int i14 = ~((i13 & (-409780500)) | ((-409780500) ^ i13));
        int i15 = (i14 & (-1022228980)) | (i14 ^ (-1022228980));
        int i16 = (i12 - (~(-(-(((i10 & i15) | (i15 ^ i10)) * 407))))) - 1;
        int i17 = ~((750860784 & component9) | (750860784 ^ component9));
        int i18 = ((~((component9 & 409780499) | (409780499 ^ component9))) | (i17 & (-1022228980)) | ((-1022228980) ^ i17)) * 407;
        int i19 = (i16 & i18) + (i18 | i16);
        int component92 = yY18494.component9();
        int i20 = ~component92;
        int i21 = (i20 & 811780299) | (811780299 ^ i20);
        int i22 = -(-((~((i21 & (-987191033)) | (i21 ^ (-987191033)))) * 130));
        int i23 = ((-470412523) & i22) + (i22 | (-470412523));
        int i24 = ((i23 | 1083537216) << 1) - (1083537216 ^ i23);
        int i25 = ~((component92 & (-177542705)) | ((-177542705) ^ component92));
        int i26 = ((i25 & 2131971) | (2131971 ^ i25)) * 130;
        if (i19 <= ((i24 | i26) << 1) - (i26 ^ i24)) {
            throw null;
        }
        String optString = jSONObject2.optString(str2);
        JSONObject jSONObject3 = jSONObject.getJSONObject(AbstractC1978n.a());
        int i27 = AbstractC1978n.f28305p;
        String str3 = AbstractC1978n.f28304o;
        int i28 = i27 + 99;
        AbstractC1978n.f28306q = i28 % 128;
        if (i28 % 2 == 0) {
            int i29 = 84 / 0;
        }
        String j10 = AbstractC1940f1.j(str3, jSONObject3);
        Intrinsics.checkNotNull(optString);
        ((s3) this.f27196e).getClass();
        switch (optString.hashCode()) {
            case -1990169961:
                if (optString.equals("TooManyRequests")) {
                    if (j10 == null) {
                        j10 = "Too many requests, rate limit exceeded";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.B(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -1303088388:
                if (optString.equals("SubscriptionNotActive")) {
                    if (j10 == null) {
                        j10 = "Subscription is not active";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.z(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -1156046805:
                if (optString.equals("ProxyIntegrationSecretEnvironmentMismatch")) {
                    if (j10 == null) {
                        j10 = "Proxy integration secret environment mismatch";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.v(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -1101868394:
                if (optString.equals("InstallationMethodRestricted")) {
                    if (j10 == null) {
                        j10 = "The installation method of the agent is not allowed for the customer";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.k(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -681021288:
                if (optString.equals("TokenRequired")) {
                    if (j10 == null) {
                        j10 = "API key required";
                    }
                    b7 = new C1706d(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -93106615:
                if (optString.equals("InvalidProxyIntegrationHeaders")) {
                    if (j10 == null) {
                        j10 = "Invalid proxy integration headers";
                    }
                    b7 = new InvalidProxyIntegrationHeaders(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case -20338522:
                if (optString.equals("RequestCannotBeParsed")) {
                    if (j10 == null) {
                        j10 = "Request cannot be parsed";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.w(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 122916850:
                if (optString.equals("RequestTimeout")) {
                    if (j10 == null) {
                        j10 = "Server-side timeout";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.x(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 362177024:
                if (optString.equals("NotAvailableForCrawlBots")) {
                    if (j10 == null) {
                        j10 = "Not available for crawl bots";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.s(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 624688872:
                if (optString.equals("HeaderRestricted")) {
                    if (j10 == null) {
                        j10 = "Not available with restricted header";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.j(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 690582241:
                if (optString.equals("WrongRegion")) {
                    unknownError = new com.fingerprintjs.android.fpjs_pro.D(str, "Wrong region");
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1162785692:
                if (optString.equals("OriginNotAvailable")) {
                    if (j10 == null) {
                        j10 = "Not available for this origin";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.t(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1265438056:
                if (optString.equals("TokenNotFound")) {
                    if (j10 == null) {
                        j10 = "API key not found";
                    }
                    b7 = new C1705c(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1281821581:
                if (optString.equals("InvalidProxyIntegrationSecret")) {
                    if (j10 == null) {
                        j10 = "Invalid proxy integration secret";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.l(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1560111262:
                if (optString.equals("NotAvailableWithoutUA")) {
                    if (j10 == null) {
                        j10 = "Not available when User-Agent is unspecified";
                    }
                    b7 = new NotAvailableWithoutUA(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1574918403:
                if (optString.equals("UnsupportedVersion")) {
                    if (j10 == null) {
                        j10 = "Android agent version not supported";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.C(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1586242120:
                if (optString.equals("PackageNotAuthorized")) {
                    if (j10 == null) {
                        j10 = "Not available for this package";
                    }
                    b7 = new com.fingerprintjs.android.fpjs_pro.u(str, j10);
                    unknownError = b7;
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 1729519372:
                if (optString.equals("TokenExpired")) {
                    unknownError = new C1703a(str, "API key expired");
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            case 2096857181:
                if (optString.equals("Failed")) {
                    unknownError = new com.fingerprintjs.android.fpjs_pro.g(str, "Request failed");
                    break;
                }
                unknownError = new UnknownError(str, "Unknown error.");
                break;
            default:
                unknownError = new UnknownError(str, "Unknown error.");
                break;
        }
        int i30 = f27194i;
        int i31 = (i30 & 91) + (i30 | 91);
        f27193h = i31 % 128;
        if (i31 % 2 != 0) {
            int i32 = 36 / 0;
        }
        return unknownError;
    }
}
