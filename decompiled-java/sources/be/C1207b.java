package be;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.StrictMode;
import android.util.Log;
import de.C3727g0;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: be.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1207b {

    /* JADX INFO: renamed from: a */
    public final C1211f f5032a;

    public C1207b(C1211f c1211f) {
        this.f5032a = c1211f;
    }

    /* JADX INFO: renamed from: c */
    public static final int m6625c(AssetManager assetManager, File file) {
        int iIntValue = ((Integer) C3727g0.m19319d(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
        Log.d("SplitCompat", "addAssetPath completed with " + iIntValue);
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6626a(Context context, Set set) {
        AssetManager assets = context.getAssets();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m6625c(assets, (File) it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m6627b(Context context, Set set) {
        StrictMode.ThreadPolicy threadPolicy;
        try {
            threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.allowThreadDiskReads();
                StrictMode.allowThreadDiskWrites();
            } catch (Exception e10) {
                e = e10;
                Log.i("SplitCompat", "Unable to set up strict mode.", e);
            }
        } catch (Exception e11) {
            e = e11;
            threadPolicy = null;
        }
        try {
            try {
                HashSet hashSet = new HashSet();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    hashSet.add(this.f5032a.m6643g((String) it.next()));
                }
                m6626a(context, hashSet);
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Exception e12) {
                Log.e("SplitCompat", "Error installing additional splits", e12);
                if (threadPolicy == null) {
                    return false;
                }
                StrictMode.setThreadPolicy(threadPolicy);
                return false;
            }
        } catch (Throwable th2) {
            if (threadPolicy != null) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            throw th2;
        }
        return true;
    }
}
