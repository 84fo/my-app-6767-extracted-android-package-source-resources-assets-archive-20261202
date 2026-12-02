package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import p409r5.AbstractC10587a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC10587a abstractC10587a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1961a = (IconCompat) abstractC10587a.m41910v(remoteActionCompat.f1961a, 1);
        remoteActionCompat.f1962b = abstractC10587a.m41900l(remoteActionCompat.f1962b, 2);
        remoteActionCompat.f1963c = abstractC10587a.m41900l(remoteActionCompat.f1963c, 3);
        remoteActionCompat.f1964d = (PendingIntent) abstractC10587a.m41906r(remoteActionCompat.f1964d, 4);
        remoteActionCompat.f1965e = abstractC10587a.m41896h(remoteActionCompat.f1965e, 5);
        remoteActionCompat.f1966f = abstractC10587a.m41896h(remoteActionCompat.f1966f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC10587a abstractC10587a) {
        abstractC10587a.m41912x(false, false);
        abstractC10587a.m41887M(remoteActionCompat.f1961a, 1);
        abstractC10587a.m41878D(remoteActionCompat.f1962b, 2);
        abstractC10587a.m41878D(remoteActionCompat.f1963c, 3);
        abstractC10587a.m41882H(remoteActionCompat.f1964d, 4);
        abstractC10587a.m41914z(remoteActionCompat.f1965e, 5);
        abstractC10587a.m41914z(remoteActionCompat.f1966f, 6);
    }
}
