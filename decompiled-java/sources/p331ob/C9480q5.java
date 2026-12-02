package p331ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.AbstractC1845b1;
import java.util.Objects;

/* JADX INFO: renamed from: ob.q5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9480q5 extends AbstractC1845b1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9513s5 f35848a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9480q5(C9513s5 c9513s5, Context context, String str) {
        super(context, "google_app_measurement_local.db", null, 1);
        Objects.requireNonNull(c9513s5);
        this.f35848a = c9513s5;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e10) {
            throw e10;
        } catch (SQLiteException unused) {
            C9397l7 c9397l7 = this.f35848a.f35744a;
            c9397l7.mo38001a().m37621o().m38561a("Opening the local database failed, dropping and recreating it");
            c9397l7.m38018w();
            if (!c9397l7.mo38004d().getDatabasePath("google_app_measurement_local.db").delete()) {
                c9397l7.mo38001a().m37621o().m38562b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e11) {
                this.f35848a.f35744a.mo38001a().m37621o().m38562b("Failed to open local database. Events will bypass local storage", e11);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C9587x.m38477b(this.f35848a.f35744a.mo38001a(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
        C9587x.m38476a(this.f35848a.f35744a.mo38001a(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", C9513s5.f35911e);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
