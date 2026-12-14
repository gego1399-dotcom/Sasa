package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.provider.parser.ImagesResponseParser;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ImagesRequest implements Parcelable {
    public static final Parcelable.Creator<ImagesRequest> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, ImageDetail> f39650a;

    public class a implements Parcelable.Creator<ImagesRequest> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImagesRequest createFromParcel(Parcel parcel) {
            return new ImagesRequest(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImagesRequest[] newArray(int i10) {
            return new ImagesRequest[i10];
        }
    }

    public /* synthetic */ ImagesRequest(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Deprecated
    public static ImagesRequest createFromJson(JSONObject jSONObject) throws JSONException {
        try {
            return new ImagesResponseParser().parse(jSONObject.toString());
        } catch (Exception e10) {
            Logger.error(e10);
            throw new JSONException(e10.getMessage());
        }
    }

    public void addValues(ImagesRequest imagesRequest) {
        if (imagesRequest != null) {
            this.f39650a.putAll(imagesRequest.getImagesRequestMap());
        }
    }

    public boolean containsPaymentBrand(String str) {
        return this.f39650a.containsKey(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f39650a.equals(((ImagesRequest) obj).f39650a);
    }

    public Map<String, ImageDetail> getImagesRequestMap() {
        return this.f39650a;
    }

    public int hashCode() {
        return this.f39650a.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f39650a.size();
        parcel.writeInt(size);
        if (size > 0) {
            for (Map.Entry<String, ImageDetail> entry : this.f39650a.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeParcelable(entry.getValue(), 0);
            }
        }
    }

    public ImagesRequest(Map<String, ImageDetail> map) {
        this.f39650a = map;
    }

    private ImagesRequest(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt > 0) {
            this.f39650a = new LinkedHashMap();
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f39650a.put(parcel.readString(), (ImageDetail) parcel.readParcelable(ImageDetail.class.getClassLoader()));
            }
            return;
        }
        this.f39650a = Collections.EMPTY_MAP;
    }
}
