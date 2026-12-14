package com.braze;

import A.B;
import B.I;
import B5.C0176b;
import B5.C0182h;
import B5.C0198y;
import B5.L;
import B5.P;
import B5.Q;
import B5.S;
import B5.T;
import B5.V;
import B5.W;
import B5.X;
import B5.Y;
import B5.Z;
import Rh.C;
import com.braze.BrazeUser;
import com.braze.enums.BrazeDateFormat;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.managers.p0;
import com.braze.managers.r;
import com.braze.models.k;
import com.braze.models.outgoing.AttributionData;
import com.braze.models.outgoing.BrazeLocation;
import com.braze.storage.k2;
import com.braze.storage.w2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.ValidationUtils;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import dl.J;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\u0015J\u0017\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010\u0015J\u0017\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020+¢\u0006\u0004\b0\u0010.J\u0015\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0015J\u0015\u00103\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0015J\u0017\u00105\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u0010\u0015J\u0017\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u0010\u0015J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010¢\u0006\u0004\b:\u0010;J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u001e¢\u0006\u0004\b:\u0010<J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u0012J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020=¢\u0006\u0004\b:\u0010>J)\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\b:\u0010AJ\u001d\u0010B\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bB\u0010\u0012J\u001d\u0010C\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u0012J%\u0010F\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060D¢\u0006\u0004\bF\u0010GJ\u001d\u0010J\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\b\b\u0002\u0010L\u001a\u00020\u001eH\u0007¢\u0006\u0004\bM\u0010<J\u0015\u0010N\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0006¢\u0006\u0004\bN\u0010\u0015J\u0017\u0010Q\u001a\u00020\u00102\b\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bQ\u0010RJC\u0010Y\u001a\u00020X2\u0006\u0010S\u001a\u00020=2\u0006\u0010T\u001a\u00020=2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\bY\u0010ZJ%\u0010[\u001a\u00020X2\u0006\u00108\u001a\u00020\u00062\u0006\u0010S\u001a\u00020=2\u0006\u0010T\u001a\u00020=¢\u0006\u0004\b[\u0010\\J)\u0010]\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00012\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H¢\u0006\u0004\b_\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010`R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010h\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/braze/BrazeUser;", "", "Lcom/braze/storage/w2;", "userCache", "Lcom/braze/managers/m0;", "brazeManager", "", "internalUserId", "Lcom/braze/managers/p0;", "locationManager", "Lcom/braze/storage/k2;", "serverConfigStorageProvider", "<init>", "(Lcom/braze/storage/w2;Lcom/braze/managers/m0;Ljava/lang/String;Lcom/braze/managers/p0;Lcom/braze/storage/k2;)V", "alias", "label", "", "addAlias", "(Ljava/lang/String;Ljava/lang/String;)Z", "firstName", "setFirstName", "(Ljava/lang/String;)Z", "lastName", "setLastName", "email", "setEmail", "Lcom/braze/enums/Gender;", "gender", "setGender", "(Lcom/braze/enums/Gender;)Z", "", "year", "Lcom/braze/enums/Month;", "month", "day", "setDateOfBirth", "(ILcom/braze/enums/Month;I)Z", "country", "setCountry", "homeCity", "setHomeCity", "language", "setLanguage", "Lcom/braze/enums/NotificationSubscriptionType;", "emailNotificationSubscriptionType", "setEmailNotificationSubscriptionType", "(Lcom/braze/enums/NotificationSubscriptionType;)Z", "pushNotificationSubscriptionType", "setPushNotificationSubscriptionType", "subscriptionGroupId", "addToSubscriptionGroup", "removeFromSubscriptionGroup", "phoneNumber", "setPhoneNumber", "lineId", "setLineId", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "setCustomUserAttribute", "(Ljava/lang/String;Z)Z", "(Ljava/lang/String;I)Z", "", "(Ljava/lang/String;D)Z", "Lorg/json/JSONObject;", "merge", "(Ljava/lang/String;Lorg/json/JSONObject;Z)Z", "addToCustomAttributeArray", "removeFromCustomAttributeArray", "", "values", "setCustomAttributeArray", "(Ljava/lang/String;[Ljava/lang/String;)Z", "", "secondsFromEpoch", "setCustomUserAttributeToSecondsFromEpoch", "(Ljava/lang/String;J)Z", "incrementValue", "incrementCustomUserAttribute", "unsetCustomUserAttribute", "Lcom/braze/models/outgoing/AttributionData;", "attributionData", "setAttributionData", "(Lcom/braze/models/outgoing/AttributionData;)Z", Param.LATITUDE, Param.LONGITUDE, Param.ALTITUDE, Param.ACCURACY, FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, "", "setLastKnownLocation", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "setLocationCustomAttribute", "(Ljava/lang/String;DD)V", "setCustomAttribute", "(Ljava/lang/String;Ljava/lang/Object;Z)Z", "setCustomAttributeToSecondsFromEpoch", "Lcom/braze/storage/w2;", "Lcom/braze/managers/m0;", "Ljava/lang/String;", "Lcom/braze/managers/p0;", "Lcom/braze/storage/k2;", "Ljava/util/concurrent/locks/ReentrantLock;", "userIdLock", "Ljava/util/concurrent/locks/ReentrantLock;", "userId", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BrazeUser {
    private final com.braze.managers.m0 brazeManager;
    private volatile String internalUserId;
    private final p0 locationManager;
    private final k2 serverConfigStorageProvider;
    private final w2 userCache;
    private final ReentrantLock userIdLock;

    public BrazeUser(w2 userCache, com.braze.managers.m0 brazeManager, String internalUserId, p0 locationManager, k2 serverConfigStorageProvider) {
        Intrinsics.d(userCache, "userCache");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(internalUserId, "internalUserId");
        Intrinsics.d(locationManager, "locationManager");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.userCache = userCache;
        this.brazeManager = brazeManager;
        this.internalUserId = internalUserId;
        this.locationManager = locationManager;
        this.serverConfigStorageProvider = serverConfigStorageProvider;
        this.userIdLock = new ReentrantLock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$4() {
        return "Invalid alias parameter: alias is required to be non-null and non-empty. Not adding alias.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$5() {
        return "Invalid label parameter: label is required to be non-null and non-empty. Not adding alias.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$7(String str) {
        return C.p("Failed to set alias: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToCustomAttributeArray$lambda$51() {
        return "Custom attribute key was invalid. Not adding to attribute array.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToCustomAttributeArray$lambda$52(String str) {
        return B.m("Failed to add custom attribute with key '", str, "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToSubscriptionGroup$lambda$27() {
        return "Invalid subscription group ID: subscription group ID is required to be non-null and non-empty. Not adding user to subscription group.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToSubscriptionGroup$lambda$29(String str) {
        return C.p("Failed to add user to subscription group ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String incrementCustomUserAttribute$lambda$58(String str, int i10) {
        return "Failed to increment custom attribute " + str + " by " + i10 + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromCustomAttributeArray$lambda$53() {
        return "Custom attribute key was invalid. Not removing from attribute array.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromCustomAttributeArray$lambda$54(String str) {
        return B.m("Failed to remove custom attribute with key '", str, "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromSubscriptionGroup$lambda$30() {
        return "Invalid subscription group ID: subscription group ID is required to be non-null and non-empty. Not removing user from subscription group.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromSubscriptionGroup$lambda$32(String str) {
        return C.p("Failed to remove user from subscription group ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setAttributionData$lambda$61() {
        return "Failed to set attribution data.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCountry$lambda$19() {
        return "Invalid country parameter: country is required to be non-blank. Not setting country.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCountry$lambda$20(String str) {
        return C.p("Failed to set country to: ", str);
    }

    public static /* synthetic */ boolean setCustomAttribute$default(BrazeUser brazeUser, String str, Object obj, boolean z5, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            z5 = false;
        }
        return brazeUser.setCustomAttribute(str, obj, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$70() {
        return "Custom attribute key cannot be null.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$73$lambda$71(String str, Object obj) {
        return "Could not add unsupported custom attribute value with key: " + str + " and value: " + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$73$lambda$72(String str, Object obj) {
        return "Could not build NestedCustomAttributeEvent for key " + str + " and " + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttributeArray$lambda$55(String str) {
        return B.m("Failed to set custom attribute array with key: '", str, "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$43(String str) {
        return B.m("Failed to set custom boolean attribute ", str, ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$44(String str) {
        return B.m("Failed to set custom integer attribute ", str, ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$47(String str) {
        return B.m("Failed to set custom string attribute ", str, ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$48(String str) {
        return B.m("Failed to set custom double attribute ", str, ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$49(String str, JSONObject jSONObject) {
        return B.o("Failed to set custom json attribute ", str, " with value \n", JsonUtils.getPrettyPrintedString(jSONObject), ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttributeToSecondsFromEpoch$lambda$57(String str, long j10) {
        return "Failed to set custom attribute " + str + " to " + j10 + " seconds from epoch.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$18(int i10, Month month, int i11) {
        StringBuilder k10 = j0.f.k(i10, month.getValue(), "Failed to set date of birth to: ", "-", "-");
        k10.append(i11);
        return k10.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$12() {
        return "Invalid email parameter: email is required to be non-empty. Not setting email.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$15$lambda$14(String str) {
        return C.p("Email address is not valid: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$16(String str) {
        return C.p("Failed to set email to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmailNotificationSubscriptionType$lambda$25(NotificationSubscriptionType notificationSubscriptionType) {
        return "Failed to set email notification subscription to: " + notificationSubscriptionType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFirstName$lambda$8() {
        return "Invalid first name parameter: first name is required to be non-empty. Not setting first name.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFirstName$lambda$9(String str) {
        return C.p("Failed to set first name to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setGender$lambda$17(Gender gender) {
        return "Failed to set gender to: " + gender;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setHomeCity$lambda$21() {
        return "Invalid home city parameter: home city is required to be non-blank. Not setting home city.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setHomeCity$lambda$22(String str) {
        return C.p("Failed to set home city to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLanguage$lambda$23() {
        return "Invalid language parameter: language is required to be non-empty. Not setting language.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLanguage$lambda$24(String str) {
        return C.p("Failed to set language to: ", str);
    }

    public static /* synthetic */ void setLastKnownLocation$default(BrazeUser brazeUser, double d7, double d8, Double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d10 = null;
        }
        if ((i10 & 8) != 0) {
            d11 = null;
        }
        if ((i10 & 16) != 0) {
            d12 = null;
        }
        brazeUser.setLastKnownLocation(d7, d8, d10, d11, d12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastKnownLocation$lambda$62() {
        return "Failed to manually set location.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastName$lambda$10() {
        return "Invalid last name parameter: last name is required to be non-empty. Not setting last name.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastName$lambda$11(String str) {
        return C.p("Failed to set last name to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$38() {
        return "Invalid LINE ID parameter: LINE ID is required to be non-empty or null. Not setting LINE ID.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$41$lambda$40(String str) {
        return C.p("LINE ID is longer than 33 characters: Failed to set LINE ID: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$42(String str) {
        return C.p("Failed to set LINE ID to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$63() {
        return "Custom location attribute key was invalid. Not setting attribute.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$64(double d7, double d8) {
        return "Cannot set custom location attribute due with invalid latitude '" + d7 + " and longitude '" + d8 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$66(String str, double d7, double d8) {
        return "Failed to set custom location attribute with key '" + str + "' and latitude '" + d7 + "' and longitude '" + d8 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$33() {
        return "Invalid phone number parameter: phone number is required to be non-empty. Not setting phone number.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$36$lambda$35(String str) {
        return C.p("Phone number contains invalid characters (allowed are digits, spaces, or any of the following +.-()): ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$37(String str) {
        return C.p("Failed to set phone number to: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNotificationSubscriptionType$lambda$26(NotificationSubscriptionType notificationSubscriptionType) {
        return "Failed to set push notification subscription to: " + notificationSubscriptionType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsetCustomUserAttribute$lambda$59() {
        return "Custom attribute key cannot be null.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsetCustomUserAttribute$lambda$60(String str) {
        return B.m("Failed to unset custom attribute ", str, ".");
    }

    public final boolean addAlias(String alias, String label) {
        BrazeUser brazeUser;
        Intrinsics.d(alias, "alias");
        Intrinsics.d(label, "label");
        if (StringsKt.G1(alias)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(9), 6, (Object) null);
            return false;
        }
        if (StringsKt.G1(label)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(10), 6, (Object) null);
            return false;
        }
        try {
            k s6 = com.braze.models.outgoing.event.b.f24849g.s(alias, label);
            if (s6 == null) {
                return false;
            }
            brazeUser = this;
            try {
                return ((r) brazeUser.brazeManager).a(s6);
            } catch (Exception e10) {
                e = e10;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25326E, (Throwable) e, false, (Function0) new C0176b(alias, 29), 4, (Object) null);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            brazeUser = this;
        }
    }

    public final boolean addToCustomAttributeArray(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(3), 6, (Object) null);
                return false;
            }
            if (com.braze.support.d.c(value)) {
                k a2 = com.braze.models.outgoing.event.b.f24849g.a(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
                if (a2 != null) {
                    return ((r) this.brazeManager).a(a2);
                }
            }
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C0176b(key, 26), 4, (Object) null);
            return false;
        }
    }

    public final boolean addToSubscriptionGroup(String subscriptionGroupId) {
        BrazeUser brazeUser;
        Intrinsics.d(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (StringsKt.G1(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0198y(28), 6, (Object) null);
                return false;
            }
            k a2 = com.braze.models.outgoing.event.b.f24849g.a(subscriptionGroupId, com.braze.enums.g.f24456a);
            if (a2 == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((r) brazeUser.brazeManager).a(a2);
                return true;
            } catch (Exception e10) {
                e = e10;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(subscriptionGroupId, 18), 4, (Object) null);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            brazeUser = this;
        }
    }

    public final String getUserId() {
        ReentrantLock reentrantLock = this.userIdLock;
        reentrantLock.lock();
        try {
            return this.internalUserId;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean incrementCustomUserAttribute(String key, int incrementValue) {
        Intrinsics.d(key, "key");
        try {
            if (com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                k a2 = com.braze.models.outgoing.event.b.f24849g.a(ValidationUtils.ensureBrazeFieldLength(key), incrementValue);
                if (a2 != null) {
                    return ((r) this.brazeManager).a(a2);
                }
            }
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new Q(key, incrementValue, 0), 4, (Object) null);
            return false;
        }
    }

    public final boolean removeFromCustomAttributeArray(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(13), 6, (Object) null);
                return false;
            }
            if (com.braze.support.d.c(value)) {
                k q5 = com.braze.models.outgoing.event.b.f24849g.q(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
                if (q5 != null) {
                    return ((r) this.brazeManager).a(q5);
                }
            }
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C0176b(key, 16), 4, (Object) null);
            return false;
        }
    }

    public final boolean removeFromSubscriptionGroup(String subscriptionGroupId) {
        BrazeUser brazeUser;
        Intrinsics.d(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (StringsKt.G1(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(6), 6, (Object) null);
                return false;
            }
            k a2 = com.braze.models.outgoing.event.b.f24849g.a(subscriptionGroupId, com.braze.enums.g.f24457b);
            if (a2 == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((r) brazeUser.brazeManager).a(a2);
                return true;
            } catch (Exception e10) {
                e = e10;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new Z(subscriptionGroupId, 0), 4, (Object) null);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            brazeUser = this;
        }
    }

    public final boolean setAttributionData(AttributionData attributionData) {
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new z(this, attributionData, null), 3);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new T(7), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCountry(String country) {
        BrazeUser brazeUser;
        if (country != null) {
            try {
                if (StringsKt.G1(country)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0198y(29), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(country, 20), 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new a0(brazeUser, country, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(country, 20), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomAttribute(String key, Object value, boolean merge) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new L(7), 6, (Object) null);
            return false;
        }
        String ensureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
        Object a2 = com.braze.support.d.f25334a.a(value, 0);
        if (a2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new P(0, key, value), 6, (Object) null);
            return false;
        }
        if (!(a2 instanceof JSONObject) || !merge) {
            J.x(com.braze.coroutine.f.f24376a, null, null, new b0(this, ensureBrazeFieldLength, a2, null), 3);
            return true;
        }
        k a10 = com.braze.models.outgoing.event.b.f24849g.a(ensureBrazeFieldLength, (JSONObject) a2);
        if (a10 != null) {
            return ((r) this.brazeManager).a(a10);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new P(1, ensureBrazeFieldLength, a2), 6, (Object) null);
        return false;
    }

    public final boolean setCustomAttributeArray(String key, String[] values) {
        Intrinsics.d(key, "key");
        Intrinsics.d(values, "values");
        try {
            if (com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                String ensureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
                ArrayList arrayList = new ArrayList(values.length);
                for (String str : values) {
                    arrayList.add(ValidationUtils.ensureBrazeFieldLength(str));
                }
                k a2 = com.braze.models.outgoing.event.b.f24849g.a(ensureBrazeFieldLength, (String[]) arrayList.toArray(new String[0]));
                if (a2 != null) {
                    return ((r) this.brazeManager).a(a2);
                }
            }
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new Z(key, 3), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomAttributeToSecondsFromEpoch(String key, long secondsFromEpoch) {
        Intrinsics.d(key, "key");
        return setCustomAttribute$default(this, key, DateTimeUtils.createDate(secondsFromEpoch), false, 4, null);
    }

    public final boolean setCustomUserAttribute(String key, boolean value) {
        String str;
        Intrinsics.d(key, "key");
        try {
            str = key;
        } catch (Exception e10) {
            e = e10;
            str = key;
        }
        try {
            return setCustomAttribute$default(this, str, Boolean.valueOf(value), false, 4, null);
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0182h(str, 6), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomUserAttributeToSecondsFromEpoch(String key, long secondsFromEpoch) {
        Intrinsics.d(key, "key");
        try {
            return setCustomAttributeToSecondsFromEpoch(key, secondsFromEpoch);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W(0, secondsFromEpoch, key), 4, (Object) null);
            return false;
        }
    }

    public final boolean setDateOfBirth(int year, Month month, int day) {
        int i10;
        int i11;
        Intrinsics.d(month, "month");
        try {
            i10 = year;
            i11 = day;
        } catch (Exception e10) {
            e = e10;
            i10 = year;
            i11 = day;
        }
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new c0(this, DateTimeUtils.formatDate$default(DateTimeUtils.createDate$default(i10, month.getValue(), i11, 0, 0, 0, 56, null), BrazeDateFormat.SHORT, null, 2, null), null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new X(i10, month, i11), 4, (Object) null);
            return false;
        }
    }

    public final boolean setEmail(String email) {
        BrazeUser brazeUser;
        String str;
        if (email != null) {
            try {
                if (StringsKt.G1(email)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(12), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new Z(email, 5), 4, (Object) null);
                return false;
            }
        }
        if (email != null) {
            int length = email.length() - 1;
            int i10 = 0;
            boolean z5 = false;
            while (i10 <= length) {
                boolean z6 = Intrinsics.e(email.charAt(!z5 ? i10 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    }
                    length--;
                } else if (z6) {
                    i10++;
                } else {
                    z5 = true;
                }
            }
            str = email.subSequence(i10, length + 1).toString();
        } else {
            str = null;
        }
        if (str != null && !ValidationUtils.isValidEmailAddress(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Z(email, 4), 7, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new d0(brazeUser, str, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new Z(email, 5), 4, (Object) null);
            return false;
        }
    }

    public final boolean setEmailNotificationSubscriptionType(NotificationSubscriptionType emailNotificationSubscriptionType) {
        Intrinsics.d(emailNotificationSubscriptionType, "emailNotificationSubscriptionType");
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new e0(this, emailNotificationSubscriptionType, null), 3);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new I(2, emailNotificationSubscriptionType), 4, (Object) null);
            return false;
        }
    }

    public final boolean setFirstName(String firstName) {
        BrazeUser brazeUser;
        if (firstName != null) {
            try {
                if (StringsKt.G1(firstName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(2), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(firstName, 25), 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new f0(brazeUser, firstName, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(firstName, 25), 4, (Object) null);
            return false;
        }
    }

    public final boolean setGender(Gender gender) {
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new g0(this, gender, null), 3);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new I(3, gender), 4, (Object) null);
            return false;
        }
    }

    public final boolean setHomeCity(String homeCity) {
        BrazeUser brazeUser;
        if (homeCity != null) {
            try {
                if (StringsKt.G1(homeCity)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(5), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(homeCity, 28), 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new h0(brazeUser, homeCity, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(homeCity, 28), 4, (Object) null);
            return false;
        }
    }

    public final boolean setLanguage(String language) {
        BrazeUser brazeUser;
        if (language != null) {
            try {
                if (StringsKt.G1(language)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(1), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(language, 24), 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new i0(brazeUser, language, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(language, 24), 4, (Object) null);
            return false;
        }
    }

    public final void setLastKnownLocation(double latitude, double longitude, Double altitude, Double accuracy, Double verticalAccuracy) {
        try {
            ((com.braze.managers.p) this.locationManager).a(new BrazeLocation(latitude, longitude, altitude, accuracy, verticalAccuracy));
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new T(8), 4, (Object) null);
        }
    }

    public final boolean setLastName(String lastName) {
        BrazeUser brazeUser;
        if (lastName != null) {
            try {
                if (StringsKt.G1(lastName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(4), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(lastName, 27), 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new j0(brazeUser, lastName, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(lastName, 27), 4, (Object) null);
            return false;
        }
    }

    public final boolean setLineId(String lineId) {
        BrazeUser brazeUser;
        String str;
        if (lineId != null) {
            try {
                if (StringsKt.G1(lineId)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(11), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new Z(lineId, 2), 4, (Object) null);
                return false;
            }
        }
        if (lineId != null) {
            int length = lineId.length() - 1;
            int i10 = 0;
            boolean z5 = false;
            while (i10 <= length) {
                boolean z6 = Intrinsics.e(lineId.charAt(!z5 ? i10 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    }
                    length--;
                } else if (z6) {
                    i10++;
                } else {
                    z5 = true;
                }
            }
            str = lineId.subSequence(i10, length + 1).toString();
        } else {
            str = null;
        }
        if (str != null && !ValidationUtils.isValidLineId(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Z(str, 1), 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new k0(brazeUser, str, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new Z(lineId, 2), 4, (Object) null);
            return false;
        }
    }

    public final void setLocationCustomAttribute(String key, final double latitude, final double longitude) {
        Intrinsics.d(key, "key");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(0), 6, (Object) null);
                return;
            }
            if (ValidationUtils.isValidLocation(latitude, longitude)) {
                k a2 = com.braze.models.outgoing.event.b.f24849g.a(ValidationUtils.ensureBrazeFieldLength(key), latitude, longitude);
                if (a2 != null) {
                    ((r) this.brazeManager).a(a2);
                    return;
                }
                return;
            }
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0() { // from class: B5.U
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String locationCustomAttribute$lambda$64;
                        locationCustomAttribute$lambda$64 = BrazeUser.setLocationCustomAttribute$lambda$64(latitude, longitude);
                        return locationCustomAttribute$lambda$64;
                    }
                }, 6, (Object) null);
            } catch (Exception e10) {
                e = e10;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new V(key, latitude, longitude, 0), 4, (Object) null);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final boolean setPhoneNumber(String phoneNumber) {
        BrazeUser brazeUser;
        String str;
        if (phoneNumber != null) {
            try {
                if (StringsKt.G1(phoneNumber)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0198y(26), 6, (Object) null);
                    return false;
                }
            } catch (Exception e10) {
                e = e10;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(phoneNumber, 23), 4, (Object) null);
                return false;
            }
        }
        if (phoneNumber != null) {
            int length = phoneNumber.length() - 1;
            int i10 = 0;
            boolean z5 = false;
            while (i10 <= length) {
                boolean z6 = Intrinsics.e(phoneNumber.charAt(!z5 ? i10 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    }
                    length--;
                } else if (z6) {
                    i10++;
                } else {
                    z5 = true;
                }
            }
            str = phoneNumber.subSequence(i10, length + 1).toString();
        } else {
            str = null;
        }
        if (str != null && !ValidationUtils.isValidPhoneNumber(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0176b(str, 19), 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new l0(brazeUser, str, null), 3);
            return true;
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(phoneNumber, 23), 4, (Object) null);
            return false;
        }
    }

    public final boolean setPushNotificationSubscriptionType(NotificationSubscriptionType pushNotificationSubscriptionType) {
        Intrinsics.d(pushNotificationSubscriptionType, "pushNotificationSubscriptionType");
        try {
            J.x(com.braze.coroutine.f.f24376a, null, null, new m0(this, pushNotificationSubscriptionType, null), 3);
            return true;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new Y(0, pushNotificationSubscriptionType), 4, (Object) null);
            return false;
        }
    }

    public final boolean unsetCustomUserAttribute(String key) {
        Intrinsics.d(key, "key");
        try {
            if (com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                J.x(com.braze.coroutine.f.f24376a, null, null, new n0(this, key, null), 3);
                return true;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0198y(27), 6, (Object) null);
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C0176b(key, 17), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomUserAttribute(String key, int value) {
        String str;
        Intrinsics.d(key, "key");
        try {
            str = key;
        } catch (Exception e10) {
            e = e10;
            str = key;
        }
        try {
            return setCustomAttribute$default(this, str, Integer.valueOf(value), false, 4, null);
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(str, 22), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomUserAttribute(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        try {
            return setCustomAttribute$default(this, key, value, false, 4, null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C0182h(key, 5), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomUserAttribute(String key, double value) {
        String str;
        Intrinsics.d(key, "key");
        try {
            str = key;
        } catch (Exception e10) {
            e = e10;
            str = key;
        }
        try {
            return setCustomAttribute$default(this, str, Double.valueOf(value), false, 4, null);
        } catch (Exception e11) {
            e = e11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e, false, (Function0) new C0176b(str, 21), 4, (Object) null);
            return false;
        }
    }

    public final boolean setCustomUserAttribute(String key, JSONObject value, boolean merge) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        try {
            return setCustomAttribute(key, value, merge);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new S(value, key, 0), 4, (Object) null);
            return false;
        }
    }
}
