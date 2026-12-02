package com.roblox.protocols.mediapicker;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.RequestHandler;
import com.roblox.universalapp.messagebus.RequestHandlerAsync;
import com.roblox.universalapp.messagebus.Response;
import com.roblox.universalapp.messagebus.ResponseCallback;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p089e.ActivityC3984p;
import p143g.AbstractC5477d;
import p143g.C5483j;
import p143g.InterfaceC5475b;
import p158h.C6067f;
import p627zl.InterfaceC13872f;

/* JADX INFO: loaded from: classes2.dex */
public class MediaPickerProtocol {

    /* JADX INFO: renamed from: f */
    public static final HashMap<String, C6067f.h> f12770f = new C3146a();

    /* JADX INFO: renamed from: a */
    public ResponseCallback f12771a;

    /* JADX INFO: renamed from: b */
    public String f12772b;

    /* JADX INFO: renamed from: c */
    public WeakReference<Activity> f12773c;

    /* JADX INFO: renamed from: d */
    public AbstractC5477d<C5483j> f12774d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13872f f12775e;

    /* JADX INFO: renamed from: com.roblox.protocols.mediapicker.MediaPickerProtocol$a */
    public class C3146a extends HashMap<String, C6067f.h> {
        public C3146a() {
            put(MediaPickerProtocol.getAssetTypeImages(), C6067f.d.f23346a);
            put(MediaPickerProtocol.getAssetTypeVideos(), C6067f.g.f23347a);
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.mediapicker.MediaPickerProtocol$b */
    public class C3147b implements RequestHandler {
        public C3147b() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            Response response = new Response();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(MediaPickerProtocol.getAvailableParamName(), true);
                response.params = jSONObject2;
                return response;
            } catch (JSONException e10) {
                Log.e("MediaPickerProtocol", "Indicating available on Android failed with error: " + e10.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.mediapicker.MediaPickerProtocol$c */
    public static class C3148c {

        /* JADX INFO: renamed from: a */
        public static final MediaPickerProtocol f12777a = new MediaPickerProtocol();
    }

    /* JADX INFO: renamed from: com.roblox.protocols.mediapicker.MediaPickerProtocol$d */
    public class C3149d implements RequestHandlerAsync {
        public C3149d() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandlerAsync
        public void run(JSONObject jSONObject, ResponseCallback responseCallback) {
            MediaPickerProtocol.this.f12771a = responseCallback;
            if (MediaPickerProtocol.this.f12773c == null || MediaPickerProtocol.this.f12773c.get() == null) {
                Log.e("MediaPickerProtocol", "No Activity found while checking permissions");
                return;
            }
            try {
                MediaPickerProtocol.this.f12772b = jSONObject.getString(MediaPickerProtocol.getAssetTypeParamName());
                if (!C6067f.m26542c()) {
                    MediaPickerProtocol.this.f12775e.mo27885a();
                } else {
                    Log.i("MediaPickerProtocol", "Permissions already granted for photo album");
                    MediaPickerProtocol.this.m16408n();
                }
            } catch (JSONException unused) {
                Log.e("MediaPickerProtocol", "Error parsing asset type.");
            }
        }
    }

    public MediaPickerProtocol() {
        MessageBus.getInstance().setRequestHandler(getProtocolName(), getPickMediaId(), new C3149d());
        MessageBus.getInstance().setRequestHandler(getProtocolName(), getIsAvailableId(), new C3147b());
    }

    private static native String getAssetFilePathParamName();

    public static native String getAssetTypeImages();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getAssetTypeParamName();

    public static native String getAssetTypeVideos();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getAvailableParamName();

    private static native String getErrorParamName();

    private static native String getIsAvailableId();

    private static native String getPermissionsParamName();

    private static native String getPickMediaId();

    private static native String getProtocolName();

    public static native String getSourceTypeCamera();

    public static native void initializeMediaPickerProtocol();

    /* JADX INFO: renamed from: o */
    public static synchronized MediaPickerProtocol m16402o() {
        return C3148c.f12777a;
    }

    public static native void onMediaPickerResponse(long j10, byte[] bArr, String str);

    /* JADX INFO: renamed from: i */
    public final String m16403i(Uri uri) {
        Cursor cursorQuery;
        int columnIndex;
        WeakReference<Activity> weakReference = this.f12773c;
        String string = null;
        if (weakReference == null || weakReference.get() == null) {
            Log.e("MediaPickerProtocol", "No Activity found while checking permissions");
            return null;
        }
        Activity activity = this.f12773c.get();
        if (C6067f.m26542c()) {
            cursorQuery = activity.getContentResolver().query(uri, null, null, null, null);
        } else {
            String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            if ("image".equals(str)) {
                cursorQuery = activity.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_id=?", new String[]{str2}, null);
            } else {
                cursorQuery = "video".equals(str) ? activity.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null, "_id=?", new String[]{str2}, null) : null;
            }
        }
        if (cursorQuery == null) {
            Log.e("MediaPickerProtocol", "Picked URI is invalid");
            return null;
        }
        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) != -1) {
            string = cursorQuery.getString(columnIndex);
        }
        cursorQuery.close();
        return string;
    }

    /* JADX INFO: renamed from: j */
    public void m16404j(Uri uri) {
        if (uri == null) {
            Log.d("MediaPickerProtocol", "No media selected");
            Response response = new Response();
            response.telemetryResponseCode = 1;
            try {
                response.params.put(getAssetTypeParamName(), this.f12772b);
                response.params.put(getAssetFilePathParamName(), BuildConfig.FLAVOR);
                response.params.put(getErrorParamName(), BuildConfig.FLAVOR);
                response.params.put(getPermissionsParamName(), true);
            } catch (JSONException unused) {
                Log.e("MediaPickerProtocol", "Exception while writing response for pick media request");
            }
            this.f12771a.run(response);
            return;
        }
        String strM16403i = m16403i(uri);
        Log.d("MediaPickerProtocol", "Selected file path: " + strM16403i);
        Response response2 = new Response();
        try {
            response2.params.put(getAssetTypeParamName(), this.f12772b);
            response2.params.put(getAssetFilePathParamName(), strM16403i);
            response2.params.put(getErrorParamName(), BuildConfig.FLAVOR);
            response2.params.put(getPermissionsParamName(), true);
        } catch (JSONException unused2) {
            Log.e("MediaPickerProtocol", "Exception while handling pick media request");
        }
        this.f12771a.run(response2);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m16405k(C6067f.h hVar) {
        this.f12774d.m24957b(new C5483j.a().m25005d(hVar).m25002a());
    }

    /* JADX INFO: renamed from: l */
    public void m16406l(ActivityC3984p activityC3984p) {
        this.f12773c = new WeakReference<>(activityC3984p);
        this.f12774d = activityC3984p.mo20193h(new C6067f(), new InterfaceC5475b() { // from class: zl.a
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f50359a.m16404j((Uri) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public void m16407m(ActivityC3984p activityC3984p, InterfaceC13872f interfaceC13872f) {
        this.f12773c = new WeakReference<>(activityC3984p);
        this.f12775e = interfaceC13872f;
        initializeMediaPickerProtocol();
    }

    /* JADX INFO: renamed from: n */
    public final void m16408n() {
        final C6067f.h hVar = f12770f.get(this.f12772b);
        if (hVar == null) {
            Log.e("MediaPickerProtocol", "Media Type must be either IMAGES or VIDEOS");
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: zl.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50360a.m16405k(hVar);
                }
            });
        }
    }
}
