package com.huawei.hms.flutter.map;

import I2.C0484b;
import Oh.b;
import Ph.a;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.r;
import com.huawei.hms.flutter.map.constants.Channel;
import com.huawei.hms.flutter.map.constants.Method;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.flutter.map.map.MapFactory;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.flutter.map.utils.ToJson;
import com.huawei.hms.maps.MapsInitializer;
import com.huawei.hms.maps.common.util.CoordinateConverter;
import com.huawei.hms.maps.common.util.DistanceCalculator;
import com.huawei.hms.maps.model.LatLng;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class HmsMap implements Application.ActivityLifecycleCallbacks, b, a, DefaultLifecycleObserver, d {
    public static final int CREATED = 1;
    public static final int DESTROYED = 6;
    public static final int PAUSED = 4;
    public static final int RESUMED = 3;
    public static final int STARTED = 2;
    public static final int STOPPED = 5;
    private FlutterPlugin$FlutterPluginBinding flutterPluginBinding;
    private r lifecycle;
    private MethodChannel mapUtils;
    private int registrarActivityHashCode;
    private final AtomicInteger state = new AtomicInteger(0);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            this.state.set(1);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            this.state.set(6);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            this.state.set(4);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            this.state.set(3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            this.state.set(2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.hashCode() == this.registrarActivityHashCode) {
            this.state.set(5);
        }
    }

    @Override // Ph.a
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        if (this.flutterPluginBinding == null) {
            return;
        }
        activityPluginBinding.getActivity().getIntent().putExtra("background_mode", "transparent");
        this.registrarActivityHashCode = activityPluginBinding.getActivity().hashCode();
        r lifecycle = activityPluginBinding.getLifecycle().getLifecycle();
        this.lifecycle = lifecycle;
        lifecycle.a(this);
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.flutterPluginBinding;
        ((C0484b) flutterPlugin$FlutterPluginBinding.f47280e).d(Channel.CHANNEL, new MapFactory(this.state, flutterPlugin$FlutterPluginBinding.f47278c, activityPluginBinding.getActivity(), this.lifecycle, activityPluginBinding.getActivity().hashCode()));
    }

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.flutterPluginBinding = flutterPlugin$FlutterPluginBinding;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, Channel.MAP_UTILS);
        this.mapUtils = methodChannel;
        methodChannel.b(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(InterfaceC1349x interfaceC1349x) {
        this.state.set(1);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(InterfaceC1349x interfaceC1349x) {
        this.state.set(6);
    }

    @Override // Ph.a
    public void onDetachedFromActivity() {
        r rVar = this.lifecycle;
        if (rVar != null) {
            rVar.c(this);
        }
    }

    @Override // Ph.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.flutterPluginBinding = null;
        this.mapUtils = null;
    }

    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        switch (str) {
            case "[MapUtil]setApiKey":
                String convert = Convert.toString(obj);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.SET_API_KEY);
                MapsInitializer.setApiKey(convert);
                result.success(Boolean.TRUE);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.SET_API_KEY);
                break;
            case "[MapUtil]initializeMap":
                if (this.flutterPluginBinding != null) {
                    String convert2 = Convert.toString(obj);
                    HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.INITIALIZE_MAP);
                    if (convert2 != null) {
                        MapsInitializer.initialize(this.flutterPluginBinding.f47276a, convert2);
                    } else {
                        MapsInitializer.initialize(this.flutterPluginBinding.f47276a);
                    }
                    result.success(Boolean.TRUE);
                    HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.INITIALIZE_MAP);
                    break;
                }
                break;
            case "[MapUtil]convertCoordinate":
                LatLng latLng = Convert.toLatLng(obj);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.CONVERT_COORDINATE);
                result.success(ToJson.latLng(new CoordinateConverter().convert(latLng)));
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.CONVERT_COORDINATE);
                break;
            case "[MapUtil]distanceCalculator":
                if (this.flutterPluginBinding != null) {
                    List<LatLng> latLngStartEnd = Convert.toLatLngStartEnd(obj);
                    HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.DISTANCE_CALCULATOR);
                    result.success(Double.valueOf(DistanceCalculator.computeDistanceBetween(latLngStartEnd.get(0), latLngStartEnd.get(1))));
                    HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.DISTANCE_CALCULATOR);
                    break;
                }
                break;
            case "[MapUtil]setAccessToken":
                String convert3 = Convert.toString(obj);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.SET_ACCESS_TOKEN);
                MapsInitializer.setAccessToken(convert3);
                result.success(Boolean.TRUE);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.SET_ACCESS_TOKEN);
                break;
            case "[MapUtil]disableLogger":
                FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.flutterPluginBinding;
                if (flutterPlugin$FlutterPluginBinding != null) {
                    HMSLogger.getInstance(flutterPlugin$FlutterPluginBinding.f47276a).disableLogger();
                    break;
                }
                break;
            case "[MapUtil]enableLogger":
                FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding2 = this.flutterPluginBinding;
                if (flutterPlugin$FlutterPluginBinding2 != null) {
                    HMSLogger.getInstance(flutterPlugin$FlutterPluginBinding2.f47276a).enableLogger();
                    break;
                }
                break;
            case "[MapUtil]convertCoordinates":
                LatLng[] latLngList = Convert.toLatLngList(obj);
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).startMethodExecutionTimer(Method.CONVERT_COORDINATES);
                result.success(ToJson.latLngList(new CoordinateConverter().convert(latLngList)));
                HMSLogger.getInstance(this.flutterPluginBinding.f47276a).sendSingleEvent(Method.CONVERT_COORDINATES);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(InterfaceC1349x interfaceC1349x) {
        this.state.set(4);
    }

    @Override // Ph.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        r lifecycle = activityPluginBinding.getLifecycle().getLifecycle();
        this.lifecycle = lifecycle;
        lifecycle.a(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(InterfaceC1349x interfaceC1349x) {
        this.state.set(3);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(InterfaceC1349x interfaceC1349x) {
        this.state.set(2);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(InterfaceC1349x interfaceC1349x) {
        this.state.set(5);
    }
}
