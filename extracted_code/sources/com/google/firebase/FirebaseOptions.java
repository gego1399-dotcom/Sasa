package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* loaded from: classes.dex */
public final class FirebaseOptions {

    /* renamed from: a, reason: collision with root package name */
    public final String f33000a;

    /* renamed from: b, reason: collision with root package name */
    public final String f33001b;

    /* renamed from: c, reason: collision with root package name */
    public final String f33002c;

    /* renamed from: d, reason: collision with root package name */
    public final String f33003d;

    /* renamed from: e, reason: collision with root package name */
    public final String f33004e;

    /* renamed from: f, reason: collision with root package name */
    public final String f33005f;

    /* renamed from: g, reason: collision with root package name */
    public final String f33006g;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public String f33007a;

        /* renamed from: b, reason: collision with root package name */
        public String f33008b;

        /* renamed from: c, reason: collision with root package name */
        public String f33009c;

        /* renamed from: d, reason: collision with root package name */
        public String f33010d;

        /* renamed from: e, reason: collision with root package name */
        public String f33011e;

        /* renamed from: f, reason: collision with root package name */
        public String f33012f;

        /* renamed from: g, reason: collision with root package name */
        public String f33013g;

        public Builder setGaTrackingId(String str) {
            this.f33010d = str;
            return this;
        }
    }

    public FirebaseOptions(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f33001b = str;
        this.f33000a = str2;
        this.f33002c = str3;
        this.f33003d = str4;
        this.f33004e = str5;
        this.f33005f = str6;
        this.f33006g = str7;
    }

    public static FirebaseOptions a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new FirebaseOptions(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return Objects.equal(this.f33001b, firebaseOptions.f33001b) && Objects.equal(this.f33000a, firebaseOptions.f33000a) && Objects.equal(this.f33002c, firebaseOptions.f33002c) && Objects.equal(this.f33003d, firebaseOptions.f33003d) && Objects.equal(this.f33004e, firebaseOptions.f33004e) && Objects.equal(this.f33005f, firebaseOptions.f33005f) && Objects.equal(this.f33006g, firebaseOptions.f33006g);
    }

    public String getGaTrackingId() {
        return this.f33003d;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33001b, this.f33000a, this.f33002c, this.f33003d, this.f33004e, this.f33005f, this.f33006g);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f33001b).add("apiKey", this.f33000a).add("databaseUrl", this.f33002c).add("gcmSenderId", this.f33004e).add("storageBucket", this.f33005f).add("projectId", this.f33006g).toString();
    }
}
