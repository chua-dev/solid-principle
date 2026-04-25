package com.java.solid_principle.web.open;

import com.java.solid_principle.object.request.AddTodoRequest;
import com.java.solid_principle.service.TodoListService;
import com.java.solid_principle.web.MngBaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.java.solid_principle.constant.web.WebConstant.OPEN_API_PREFIX;
@RestController
@RequestMapping(OPEN_API_PREFIX + "/todo")
public class TodoListController extends MngBaseController {

    @Autowired
    private TodoListService todoListService;

    @PostMapping("/add")
    public AddTodoRequest addTodo(@RequestBody AddTodoRequest addTodoRequest) {
        return todoListService.newTask(addTodoRequest);
    }
}
