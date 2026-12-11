package no.nav.sf.henvendelse.db.handler

import com.google.gson.Gson
import no.nav.sf.henvendelse.db.config_VIEW_PAGE_SIZE
import no.nav.sf.henvendelse.db.database.PostgresDatabase
import no.nav.sf.henvendelse.db.token.TokenValidator
import org.http4k.core.HttpHandler
import org.http4k.core.Response
import org.http4k.core.Status
import java.io.File

class GuiHandler(
    database: PostgresDatabase,
    gson: Gson,
    tokenValidator: TokenValidator,
) {
    private val viewPageSize = System.getenv(config_VIEW_PAGE_SIZE).toInt()

    private fun pageCount(count: Long): Long = (count + viewPageSize - 1) / viewPageSize

    val viewHandler: HttpHandler = {
        Response(Status.OK) // .body(gson.toJson(viewData))
    }
}
