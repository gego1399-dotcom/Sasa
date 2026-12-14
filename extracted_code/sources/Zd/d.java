package Zd;

import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f19300a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f19301b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseApp f19302c;

    public d(FirebaseApp firebaseApp) {
        this.f19302c = firebaseApp;
        if (firebaseApp != null) {
            firebaseApp.a();
            this.f19300a = firebaseApp.f32990a;
        } else {
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            Log.e("FirebaseDatabase", "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database.");
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            throw new RuntimeException("You need to call FirebaseApp.initializeApp() before using Firebase Database.");
        }
    }
}
