package com.deliveryhero.perseus.logging.types;

import A.B;
import Ne.c;
import Rh.C;
import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import io.sentry.SentryBaseEvent;
import j0.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00140\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010:\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00140\u0014HÆ\u0003JÆ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00140\u0014HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\u0006HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R.\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00140\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006B"}, d2 = {"Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "", "timestamp", "", CopyAndPayFragment.BRAND_KEY, "backlogSize", "", "oldestMessageAge", "", "numberOfDeletedMessages", "batchDelay", "batchSize", "appVersionName", SentryBaseEvent.JsonKeys.PLATFORM, "country", "globalEntityId", "sdkVersion", "sessionId", "clientId", "backlogMetadata", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/Integer;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getTimestamp", "()Ljava/lang/String;", "getBrand", "getBacklogSize", "()I", "getOldestMessageAge", "()J", "getNumberOfDeletedMessages", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBatchDelay", "getBatchSize", "getAppVersionName", "getPlatform", "getCountry", "getGlobalEntityId", "getSdkVersion", "getSessionId", "getClientId", "getBacklogMetadata", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/Integer;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "equals", "", "other", "hashCode", "toString", "perseus.logging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class BackLogInfoRequest {

    @c("appVersionCode")
    private final String appVersionName;

    @c("backlogMetadata")
    private final Map<String, Map<String, Integer>> backlogMetadata;

    @c("amountOfMessagesInQueue")
    private final int backlogSize;

    @c("batchSizeDelay")
    private final long batchDelay;

    @c("batchSize")
    private final int batchSize;

    @c(CopyAndPayFragment.BRAND_KEY)
    private final String brand;

    @c("clientId")
    private final String clientId;

    @c("country")
    private final String country;

    @c("globalEntityId")
    private final String globalEntityId;

    @c("numberOfDeletedMessages")
    private final Integer numberOfDeletedMessages;

    @c("ageOfOldestMessageInQueue")
    private final long oldestMessageAge;

    @c(SentryBaseEvent.JsonKeys.PLATFORM)
    private final String platform;

    @c("sdkVersion")
    private final String sdkVersion;

    @c("sessionId")
    private final String sessionId;

    @c("timestamp")
    private final String timestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public BackLogInfoRequest(String timestamp, String brand, int i10, long j10, Integer num, long j11, int i11, String appVersionName, String platform, String str, String str2, String sdkVersion, String str3, String str4, Map<String, ? extends Map<String, Integer>> backlogMetadata) {
        Intrinsics.d(timestamp, "timestamp");
        Intrinsics.d(brand, "brand");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(sdkVersion, "sdkVersion");
        Intrinsics.d(backlogMetadata, "backlogMetadata");
        this.timestamp = timestamp;
        this.brand = brand;
        this.backlogSize = i10;
        this.oldestMessageAge = j10;
        this.numberOfDeletedMessages = num;
        this.batchDelay = j11;
        this.batchSize = i11;
        this.appVersionName = appVersionName;
        this.platform = platform;
        this.country = str;
        this.globalEntityId = str2;
        this.sdkVersion = sdkVersion;
        this.sessionId = str3;
        this.clientId = str4;
        this.backlogMetadata = backlogMetadata;
    }

    /* renamed from: component1, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* renamed from: component11, reason: from getter */
    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    /* renamed from: component12, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* renamed from: component13, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component14, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final Map<String, Map<String, Integer>> component15() {
        return this.backlogMetadata;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBacklogSize() {
        return this.backlogSize;
    }

    /* renamed from: component4, reason: from getter */
    public final long getOldestMessageAge() {
        return this.oldestMessageAge;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getNumberOfDeletedMessages() {
        return this.numberOfDeletedMessages;
    }

    /* renamed from: component6, reason: from getter */
    public final long getBatchDelay() {
        return this.batchDelay;
    }

    /* renamed from: component7, reason: from getter */
    public final int getBatchSize() {
        return this.batchSize;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAppVersionName() {
        return this.appVersionName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final BackLogInfoRequest copy(String timestamp, String brand, int backlogSize, long oldestMessageAge, Integer numberOfDeletedMessages, long batchDelay, int batchSize, String appVersionName, String platform, String country, String globalEntityId, String sdkVersion, String sessionId, String clientId, Map<String, ? extends Map<String, Integer>> backlogMetadata) {
        Intrinsics.d(timestamp, "timestamp");
        Intrinsics.d(brand, "brand");
        Intrinsics.d(appVersionName, "appVersionName");
        Intrinsics.d(platform, "platform");
        Intrinsics.d(sdkVersion, "sdkVersion");
        Intrinsics.d(backlogMetadata, "backlogMetadata");
        return new BackLogInfoRequest(timestamp, brand, backlogSize, oldestMessageAge, numberOfDeletedMessages, batchDelay, batchSize, appVersionName, platform, country, globalEntityId, sdkVersion, sessionId, clientId, backlogMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackLogInfoRequest)) {
            return false;
        }
        BackLogInfoRequest backLogInfoRequest = (BackLogInfoRequest) other;
        return Intrinsics.areEqual(this.timestamp, backLogInfoRequest.timestamp) && Intrinsics.areEqual(this.brand, backLogInfoRequest.brand) && this.backlogSize == backLogInfoRequest.backlogSize && this.oldestMessageAge == backLogInfoRequest.oldestMessageAge && Intrinsics.areEqual(this.numberOfDeletedMessages, backLogInfoRequest.numberOfDeletedMessages) && this.batchDelay == backLogInfoRequest.batchDelay && this.batchSize == backLogInfoRequest.batchSize && Intrinsics.areEqual(this.appVersionName, backLogInfoRequest.appVersionName) && Intrinsics.areEqual(this.platform, backLogInfoRequest.platform) && Intrinsics.areEqual(this.country, backLogInfoRequest.country) && Intrinsics.areEqual(this.globalEntityId, backLogInfoRequest.globalEntityId) && Intrinsics.areEqual(this.sdkVersion, backLogInfoRequest.sdkVersion) && Intrinsics.areEqual(this.sessionId, backLogInfoRequest.sessionId) && Intrinsics.areEqual(this.clientId, backLogInfoRequest.clientId) && Intrinsics.areEqual(this.backlogMetadata, backLogInfoRequest.backlogMetadata);
    }

    public final String getAppVersionName() {
        return this.appVersionName;
    }

    public final Map<String, Map<String, Integer>> getBacklogMetadata() {
        return this.backlogMetadata;
    }

    public final int getBacklogSize() {
        return this.backlogSize;
    }

    public final long getBatchDelay() {
        return this.batchDelay;
    }

    public final int getBatchSize() {
        return this.batchSize;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final Integer getNumberOfDeletedMessages() {
        return this.numberOfDeletedMessages;
    }

    public final long getOldestMessageAge() {
        return this.oldestMessageAge;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int f6 = B.f(B.e(this.backlogSize, C.e(this.timestamp.hashCode() * 31, 31, this.brand), 31), 31, this.oldestMessageAge);
        Integer num = this.numberOfDeletedMessages;
        int e10 = C.e(C.e(B.e(this.batchSize, B.f((f6 + (num == null ? 0 : num.hashCode())) * 31, 31, this.batchDelay), 31), 31, this.appVersionName), 31, this.platform);
        String str = this.country;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.globalEntityId;
        int e11 = C.e((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.sdkVersion);
        String str3 = this.sessionId;
        int hashCode2 = (e11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clientId;
        return this.backlogMetadata.hashCode() + ((hashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.timestamp;
        String str2 = this.brand;
        int i10 = this.backlogSize;
        long j10 = this.oldestMessageAge;
        Integer num = this.numberOfDeletedMessages;
        long j11 = this.batchDelay;
        int i11 = this.batchSize;
        String str3 = this.appVersionName;
        String str4 = this.platform;
        String str5 = this.country;
        String str6 = this.globalEntityId;
        String str7 = this.sdkVersion;
        String str8 = this.sessionId;
        String str9 = this.clientId;
        Map<String, Map<String, Integer>> map = this.backlogMetadata;
        StringBuilder p10 = f.p("BackLogInfoRequest(timestamp=", str, ", brand=", str2, ", backlogSize=");
        p10.append(i10);
        p10.append(", oldestMessageAge=");
        p10.append(j10);
        p10.append(", numberOfDeletedMessages=");
        p10.append(num);
        p10.append(", batchDelay=");
        p10.append(j11);
        p10.append(", batchSize=");
        p10.append(i11);
        B.z(p10, ", appVersionName=", str3, ", platform=", str4);
        B.z(p10, ", country=", str5, ", globalEntityId=", str6);
        B.z(p10, ", sdkVersion=", str7, ", sessionId=", str8);
        p10.append(", clientId=");
        p10.append(str9);
        p10.append(", backlogMetadata=");
        p10.append(map);
        p10.append(")");
        return p10.toString();
    }
}
