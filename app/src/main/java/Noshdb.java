import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;

public class Noshdb extends SQLiteOpenHelper
{
    private static final String dbnname = "noshnow.db";
    private static final int dbversion = 1;
    public static final String colid = "id";
    public static final String TableOrders = "orders"; //table
    public static final String colorderid = "order_id";
    //all items as string (single of texts)
    public static final String col_allitem_sstring = "items";
    public static final String colbilltotal = "total";
    public static final String colphone = "phone";
    public static final String colorderstatus = "status";

    // Passes the Constructor our database name and version to parent SQLiteOpenHelper
    public Noshdb(Context context)
    {
        super(context, dbname, null, dbversion);
    }

    //automat called on db creation for 1st time
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        String createTable = "CREATE TABLE " + TableOrders + " (" +
                colid + " INTEGER PRIMARY KEY AUTOINCREMENT, " + // auto ID
                colorderid + " TEXT, " + // our custom order ID
                col_allitem_sstring + " TEXT, " + // items summary text
                colbilltotal + " REAL, " + // total bill as decimal
                colphone + " TEXT, " + // payment phone number
                colorderstatus + " TEXT)"; // order status

        db.execSQL(createTable);
    }

    // Called when DATABASE_VERSION is increased - drops old table and recreates
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + TableOrders);
        onCreate(db);
    }
    public boolean insertOrder(String orderId, String items, double total, String phone) {

        // Get a writable connection to the database
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues(); //holds values
        values.put(colorderstatus, "Confirmed");
        values.put(colorderid, orderId);
        values.put(col_allitem_sstring, items);
        values.put(colphone, phone);
        values.put(colbilltotal, total);
        //insertion, -1 rets if fail
        long result = db.insert(TableOrders, null, values);
        //ret if success
        return result != -1;
    }

    // Ret db saved orders as a Cursor (test or dee order history)
    public Cursor getAllOrders()
    {
        SQLiteDatabase db = this.getReadableDatabase();
        // Run a SELECT all query and return the result
        return db.rawQuery("SELECT * FROM " + TableOrders, null);
    }
}