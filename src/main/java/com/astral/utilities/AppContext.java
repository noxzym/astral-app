package com.astral.utilities;

import com.astral.model.UserModel;
import com.astral.service.EventService;
import com.astral.service.ParticipationService;
import com.astral.service.UserService;

import lombok.Data;

@Data
public class AppContext {
    private final UserService userService;
    private final EventService eventService;
    private final ParticipationService participationService;

    private UserModel currentUser;
}
