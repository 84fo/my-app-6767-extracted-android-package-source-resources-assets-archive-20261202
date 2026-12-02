package p331ob;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C2148r6;
import com.google.android.gms.internal.measurement.C2166s6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.u */
/* JADX INFO: loaded from: classes.dex */
public final class C9539u {

    /* JADX INFO: renamed from: a */
    public final String f35970a;

    /* JADX INFO: renamed from: b */
    public long f35971b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9571w f35972c;

    public C9539u(C9571w c9571w, String str) {
        Objects.requireNonNull(c9571w);
        this.f35972c = c9571w;
        C9177s.m37501f(str);
        this.f35970a = str;
        this.f35971b = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final List m38204a() {
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f35972c.m38463u0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{this.f35970a, String.valueOf(this.f35971b)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j10 = cursorQuery.getLong(0);
                        long j11 = cursorQuery.getLong(3);
                        boolean z10 = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j10 > this.f35971b) {
                            this.f35971b = j10;
                        }
                        try {
                            C2148r6 c2148r6 = (C2148r6) C9219af.m37578W(C2166s6.m11165P(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = BuildConfig.FLAVOR;
                            }
                            c2148r6.m11143R(string);
                            c2148r6.m11146V(cursorQuery.getLong(2));
                            arrayList.add(new C9523t(j10, j11, z10, (C2166s6) c2148r6.m10620v()));
                        } catch (IOException e10) {
                            this.f35972c.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to merge raw event. appId", C9227b6.m37616x(this.f35970a), e10);
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e11) {
                this.f35972c.f35744a.mo38001a().m37621o().m38563c("Data loss. Error querying raw events batch. appId", C9227b6.m37616x(this.f35970a), e11);
            }
            return arrayList;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public C9539u(C9571w c9571w, String str, long j10) {
        Objects.requireNonNull(c9571w);
        this.f35972c = c9571w;
        C9177s.m37501f(str);
        this.f35970a = str;
        this.f35971b = c9571w.m38446b0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j10)}, -1L);
    }
}
