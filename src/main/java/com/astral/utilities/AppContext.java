package com.astral.utilities;

import com.astral.service.EventService;
import com.astral.service.ParticipationService;
import com.astral.service.UserService;

public class AppContext {
    public final UserService userService;
    public final EventService eventService;
    public final ParticipationService participationService;

    public AppContext(
            UserService userService,
            EventService eventService,
            ParticipationService participationService) {

        this.userService = userService;
        this.eventService = eventService;
        this.participationService = participationService;
    }
}
