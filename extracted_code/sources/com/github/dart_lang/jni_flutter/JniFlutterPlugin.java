package com.github.dart_lang.jni_flutter;

import Oh.b;
import Ph.a;
import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class JniFlutterPlugin implements b, a {
    private static Context context;
    private static final ConcurrentHashMap<Long, JniFlutterPlugin> pluginMap = new ConcurrentHashMap<>();
    private volatile Activity activity;
    private long engineId;

    public static Activity getActivity(long j10) {
        JniFlutterPlugin jniFlutterPlugin = pluginMap.get(Long.valueOf(j10));
        Objects.requireNonNull(jniFlutterPlugin);
        return jniFlutterPlugin.activity;
    }

    public static Context getApplicationContext() {
        return context;
    }

    private void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // Ph.a
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        setActivity(activityPluginBinding.getActivity());
    }

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        long j10 = flutterPlugin$FlutterPluginBinding.f47277b.f8106v;
        this.engineId = j10;
        context = flutterPlugin$FlutterPluginBinding.f47276a;
        pluginMap.put(Long.valueOf(j10), this);
    }

    @Override // Ph.a
    public void onDetachedFromActivity() {
        setActivity(null);
    }

    @Override // Ph.a
    public void onDetachedFromActivityForConfigChanges() {
        setActivity(null);
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.activity = null;
        pluginMap.remove(Long.valueOf(this.engineId));
    }

    @Override // Ph.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        setActivity(activityPluginBinding.getActivity());
    }
}
