package p105ei;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.engine.jni.EngineJavaCallback2;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Objects;
import p340ok.C9721q;

/* JADX INFO: renamed from: ei.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4298k extends EngineJavaCallback2 {
    /* JADX INFO: renamed from: t */
    public static OutputStream m21142t(String str) {
        File externalStoragePublicDirectory;
        Uri uriInsert;
        String strM21143u = m21143u(str);
        if (Build.VERSION.SDK_INT < 29) {
            if (strM21143u.startsWith("image/")) {
                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            } else {
                externalStoragePublicDirectory = strM21143u.startsWith("video/") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            }
            return new FileOutputStream(new File(externalStoragePublicDirectory, str));
        }
        ContentResolver contentResolver = RobloxApplication.m15178f().getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", strM21143u);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        if (strM21143u.startsWith("image/")) {
            uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        } else {
            uriInsert = strM21143u.startsWith("video/") ? contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues) : contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        }
        Objects.requireNonNull(uriInsert);
        return contentResolver.openOutputStream(uriInsert);
    }

    /* JADX INFO: renamed from: u */
    public static String m21143u(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    /* JADX INFO: renamed from: v */
    public static void m21144v(String str) {
        boolean z10;
        String str2;
        String name = new File(str).getName();
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            OutputStream outputStreamM21142t = m21142t(name);
            byte[] bArr = new byte[8192];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    break;
                } else {
                    outputStreamM21142t.write(bArr, 0, i10);
                }
            }
            fileInputStream.close();
            outputStreamM21142t.close();
            str2 = BuildConfig.FLAVOR;
            z10 = true;
        } catch (IOException e10) {
            C9721q.m38951k("DataModelJavaCallback", "saveImageToAlbum: Failed to save image with exception: \n" + e10);
            String message = e10.getMessage();
            z10 = false;
            str2 = message;
        }
        if (C1336h.m7066a().mo7087C5() && m21143u(name).equals("video/mp4")) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        NativeGLInterface.nativeImageSavedToAlbumFinished(name, z10, str2);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: c */
    public void mo16172c(int i10) {
        if (i10 == 3) {
            mo15573s().mo15606e();
        }
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: d */
    public void mo16173d() {
        InterfaceC4325x0 interfaceC4325x0Mo15573s = mo15573s();
        if (interfaceC4325x0Mo15573s != null) {
            interfaceC4325x0Mo15573s.mo15602a();
        }
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: g */
    public void mo16174g(String str) {
        InterfaceC4325x0 interfaceC4325x0Mo15573s = mo15573s();
        if (interfaceC4325x0Mo15573s != null) {
            interfaceC4325x0Mo15573s.mo15605d(str);
        }
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: h */
    public void mo16175h() {
        InterfaceC4325x0 interfaceC4325x0Mo15573s = mo15573s();
        if (interfaceC4325x0Mo15573s != null) {
            interfaceC4325x0Mo15573s.mo15604c();
        }
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: p */
    public void mo16177p(String str) {
        m21144v(str);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: r */
    public void mo16178r(long j10, boolean z10, byte[] bArr, NativeTextBoxInfo nativeTextBoxInfo) {
        InterfaceC4325x0 interfaceC4325x0Mo15573s = mo15573s();
        if (interfaceC4325x0Mo15573s != null) {
            interfaceC4325x0Mo15573s.mo15603b(j10, z10, new String(bArr, Charset.forName("UTF-8")), nativeTextBoxInfo);
        }
    }

    /* JADX INFO: renamed from: s */
    public abstract InterfaceC4325x0 mo15573s();
}
