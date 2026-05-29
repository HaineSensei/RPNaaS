package com.github.hainesensei.rpnaas

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.request.*    

fun Application.configureRouting() {
    routing {
        post("/") {
            val expr = call.receiveText()
            call.respondText(rpn(expr))
        }
    }
}

